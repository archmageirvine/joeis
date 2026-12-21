package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Greedy increasing sequence with no given length of subsequence
 * having constant differences of a given order.
 * @author Gregory Morse
 */
public class PolynomialAvoidanceSequence extends Sequence1 {
  private final int mOrder;
  private final int mLength;
  private final List<Z> mTerms = new ArrayList<>();
  private final Set<Z> mForbidden = new HashSet<>();
  private final TreeMap<Z, Set<List<Z>>> mPending = new TreeMap<>();
  private final Z[] mPrefix;
  private final Z[] mWork;
  private final Z[] mDifferences;
  private final long[] mSeed;
  private Z mLast;

  /**
   * Construct the greedy sequence.
   * @param start first term
   * @param order order of the finite differences
   * @param length length of the forbidden subsequence
   */
  protected PolynomialAvoidanceSequence(final int start, final int order, final int length) {
    this(1, order, length, start);
  }

  /**
   * Continue the specified increasing initial terms greedily.
   * @param offset first sequence index
   * @param order order of the finite differences
   * @param length length of the forbidden subsequence
   * @param initial initial terms
   */
  protected PolynomialAvoidanceSequence(final int offset, final int order, final int length, final long... initial) {
    if (order < 1 || length < 2 || order > length - 2) {
      throw new IllegalArgumentException("Expected 1 <= order <= length - 2");
    }
    if (initial.length == 0) {
      throw new IllegalArgumentException("At least one initial term is required");
    }
    for (int j = 1; j < initial.length; ++j) {
      if (initial[j] <= initial[j - 1]) {
        throw new IllegalArgumentException("Initial terms must increase");
      }
    }
    setOffset(offset);
    mOrder = order;
    mLength = length;
    mSeed = initial.clone();
    mPrefix = new Z[order + 1];
    mWork = new Z[order + 1];
    mDifferences = new Z[order + 1];
  }

  private void require(final List<Z> tail) {
    final Z next = tail.get(0);
    if (tail.size() == 1) {
      mForbidden.add(next);
    } else {
      mPending.computeIfAbsent(next, k -> new HashSet<>()).add(tail);
    }
  }

  private void predict() {
    System.arraycopy(mPrefix, 0, mWork, 0, mPrefix.length);
    mDifferences[0] = mWork[mOrder];
    for (int d = 1; d <= mOrder; ++d) {
      for (int j = mOrder; j >= d; --j) {
        mWork[j] = mWork[j].subtract(mWork[j - 1]);
      }
      mDifferences[d] = mWork[mOrder];
    }
    // The highest difference stays constant. A non-increasing continuation
    // cannot occur later in a strictly increasing sequence.
    final List<Z> tail = new ArrayList<>();
    for (int i = mOrder + 1; i < mLength; ++i) {
      final Z previous = mDifferences[0];
      for (int d = mOrder; d > 0; --d) {
        mDifferences[d - 1] = mDifferences[d - 1].add(mDifferences[d]);
      }
      if (mDifferences[0].compareTo(previous) <= 0) {
        return;
      }
      tail.add(mDifferences[0]);
    }
    require(tail);
  }

  private void prefixes(final int depth, final int start) {
    if (depth == mOrder) {
      predict();
    } else {
      for (int j = start; j <= mTerms.size() - (mOrder - depth); ++j) {
        mPrefix[depth] = mTerms.get(j);
        prefixes(depth + 1, j + 1);
      }
    }
  }

  private void quadratics() {
    // The fourth term of (a, b, c, ...) must be a - 3*b + 3*c.
    final Z end = mLast.multiply(3);
    for (int j = 1; j < mTerms.size(); ++j) {
      final Z shift = end.subtract(mTerms.get(j).multiply(3));
      for (int i = 0; i < j; ++i) {
        final Z next = mTerms.get(i).add(shift);
        if (next.compareTo(mLast) > 0) {
          mForbidden.add(next);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mTerms.size() < mSeed.length) {
      mLast = Z.valueOf(mSeed[mTerms.size()]);
      if (mForbidden.remove(mLast)) {
        throw new IllegalArgumentException("A forbidden subsequence occurs in the initial terms");
      }
      mForbidden.removeIf(v -> v.compareTo(mLast) < 0);
    } else {
      do {
        mLast = mLast.add(1);
      } while (mForbidden.remove(mLast));
    }
    if (mOrder == 1 && mLength == 3) {
      final Z doubled = mLast.multiply2();
      for (final Z term : mTerms) {
        mForbidden.add(doubled.subtract(term));
      }
    } else if (mOrder == 2 && mLength == 4) {
      quadratics();
    } else {
      mPending.headMap(mLast, false).clear();
      final Set<List<Z>> tails = mPending.remove(mLast);
      if (tails != null) {
        for (final List<Z> tail : tails) {
          require(tail.subList(1, tail.size()));
        }
      }
      mPrefix[mOrder] = mLast;
      prefixes(0, 0);
    }
    mTerms.add(mLast);
    return mLast;
  }
}
