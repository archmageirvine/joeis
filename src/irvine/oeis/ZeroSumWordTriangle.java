package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts zero-sum words with a local rule that excludes at most one predecessor.
 * @author Gregory Morse
 */
abstract class ZeroSumWordTriangle extends UpperLeftTriangle {

  private final int mOrder;
  private final int mLengthShift;
  private final Map<Integer, List<Z>> mCompleted = new HashMap<>();
  private Column mColumn;

  protected ZeroSumWordTriangle(final int order, final int lengthShift) {
    super(1, 1, 1, -1);
    mOrder = order;
    mLengthShift = lengthShift;
    hasRAM(true);
  }

  protected abstract boolean reject(int bound, int length, int previous, int last, int digit);

  protected abstract int forbiddenPredecessor(int bound, int previous, int last, int digit);

  private final class Column {
    private final int mBound;
    private final int mAlphabet;
    private int mLength = 0;
    private Z[][] mCounts = {{Z.ONE}};
    private final List<Z> mTotals = new ArrayList<>();

    Column(final int bound) {
      mBound = bound;
      mAlphabet = 2 * bound + 1;
      mTotals.add(Z.ONE);
    }

    // Sum of the available prefixes, indexed by their total after eviction.
    private Z[] join(final int tail, final int tails, final int span) {
      if (mLength < mOrder) {
        return mCounts[tail];
      }
      final Z[] counts = new Z[span];
      for (int first = 0; first < mAlphabet; ++first) {
        final Z[] src = mCounts[first * tails + tail];
        if (src != null) {
          for (int j = 0; j < src.length; ++j) {
            if (src[j] != null) {
              final int s = j + first;
              counts[s] = counts[s] == null ? src[j] : counts[s].add(src[j]);
            }
          }
        }
      }
      return counts;
    }

    private Z[] remove(final Z[] total, final Z[] remove, final int shift) {
      if (remove == null) {
        return total;
      }
      final Z[] counts = total.clone();
      for (int j = 0; j < remove.length; ++j) {
        if (remove[j] != null) {
          final Z v = counts[j + shift].subtract(remove[j]);
          counts[j + shift] = v.isZero() ? null : v;
        }
      }
      return counts;
    }

    private void extend() {
      final int order = mOrder;
      final boolean evict = mLength >= order;
      final int tails = evict ? mCounts.length / mAlphabet : mCounts.length;
      final int span = 2 * mBound * Math.max(0, mLength + 1 - order) + 1;
      final Z[][] next = new Z[tails * mAlphabet][];
      Z total = Z.ZERO;
      for (int tail = 0; tail < tails; ++tail) {
        final Z[] all = join(tail, tails, span);
        if (all != null) {
          final int last = tail % mAlphabet;
          final int previous = tail / mAlphabet;
          for (int d = 0; d < mAlphabet; ++d) {
            if (reject(mBound, mLength, previous, last, d)) {
              continue;
            }
            Z[] weights = all;
            if (evict) {
              // Remove the one predecessor forbidden by the longest window.
              final int forbidden = forbiddenPredecessor(mBound, previous, last, d);
              if (forbidden >= 0 && forbidden < mAlphabet) {
                weights = remove(all, mCounts[forbidden * tails + tail], forbidden);
              }
            }
            next[tail * mAlphabet + d] = weights;
            final int balance = (mLength + 1) * mBound - previous - last - d;
            if (balance >= 0 && balance < weights.length && weights[balance] != null) {
              total = total.add(weights[balance]);
            }
          }
        }
      }
      ++mLength;
      mCounts = next;
      mTotals.add(total);
    }

    Z count(final int length) {
      while (mLength < length) {
        extend();
      }
      return mTotals.get(length);
    }
  }

  protected final Z wordCount(final int length, final int bound) {
    if (mColumn == null || mColumn.mBound != bound) {
      mColumn = new Column(bound);
    }
    return mColumn.count(length);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int length = n + mLengthShift;
    if (mColumn != null && mColumn.mBound == k) {
      return mColumn.count(length);
    }
    final List<Z> cached = mCompleted.get(k);
    if (cached != null && cached.size() > length) {
      return cached.get(length);
    }
    if (mColumn != null) {
      mCompleted.put(mColumn.mBound, mColumn.mTotals);
    }
    mColumn = new Column(k);
    if (cached != null) {
      // Neighboring antidiagonals reuse these totals without keeping their profiles.
      mColumn.count(length + 4);
    }
    return mColumn.count(length);
  }
}
