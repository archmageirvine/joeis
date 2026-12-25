package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Greedily choose distinct positive integers whose finite subset sums avoid a given sequence.
 * @author Gregory Morse
 */
public class GreedySubsetAvoidanceSequence extends AbstractSequence {

  private final Sequence mForbidden;
  private final boolean mComplement;
  private final List<Integer> mTargets = new ArrayList<>();
  private long[] mSums = {1L};
  private int mTotal = 0;
  private int mCandidate = 1;
  private int mMissing = 0;
  private Z mNextTarget;

  /**
   * Construct the greedy sequence.
   * @param offset first sequence index
   * @param forbidden sequence of forbidden sums in increasing order
   */
  protected GreedySubsetAvoidanceSequence(final int offset, final Sequence forbidden) {
    this(offset, forbidden, false);
  }

  /**
   * Construct the greedy sequence or its unrepresented positive sums.
   * @param offset first sequence index
   * @param forbidden sequence of forbidden sums in increasing order
   * @param complement whether to return the unrepresented sums
   */
  protected GreedySubsetAvoidanceSequence(final int offset, final Sequence forbidden, final boolean complement) {
    super(offset);
    mForbidden = forbidden;
    mComplement = complement;
    mNextTarget = mForbidden.next();
  }

  private void add(final int k) {
    final int oldSize = (mTotal >>> 6) + 1;
    mTotal = Math.addExact(mTotal, k);
    mSums = Arrays.copyOf(mSums, (mTotal >>> 6) + 1);
    final int offset = k >>> 6;
    final int shift = k & 63;
    for (int j = oldSize - 1; j >= 0; --j) {
      final long w = mSums[j];
      mSums[j + offset] |= w << shift;
      if (shift != 0 && j + offset + 1 < mSums.length) {
        mSums[j + offset + 1] |= w >>> (64 - shift);
      }
    }
  }

  private int previousClearBit(final int n) {
    int j = n >>> 6;
    long clear = ~mSums[j] & (-1L >>> (63 - (n & 63)));
    while (clear == 0) {
      if (--j < 0) {
        return -1;
      }
      clear = ~mSums[j];
    }
    return (j << 6) + 63 - Long.numberOfLeadingZeros(clear);
  }

  private int nextClearBit(final int n) {
    int j = n >>> 6;
    if (j >= mSums.length) {
      return n;
    }
    long clear = ~mSums[j] & (-1L << (n & 63));
    while (clear == 0) {
      if (++j == mSums.length) {
        return Math.toIntExact((long) j << 6);
      }
      clear = ~mSums[j];
    }
    return (j << 6) + Long.numberOfTrailingZeros(clear);
  }

  private int choose(final int bound) {
    while (mCandidate <= bound) {
      final int x = mCandidate;
      final int upper = Math.addExact(mTotal, x);
      final Z ceiling = Z.valueOf(upper);
      while (mNextTarget.compareTo(ceiling) <= 0) {
        final int t = mNextTarget.intValueExact();
        if (mTargets.isEmpty() || mTargets.get(mTargets.size() - 1) != t) {
          mTargets.add(t);
        }
        mNextTarget = mForbidden.next();
      }
      int next = x;
      for (final int t : mTargets) {
        if (t >= x) {
          // All candidates in this run are prohibited by the same target t.
          final int clear = previousClearBit(t - x);
          next = Math.max(next, Math.subtractExact(t, clear));
        }
      }
      if (next == x) {
        add(x);
        mCandidate = Math.incrementExact(x);
        return x;
      }
      mCandidate = next;
    }
    return -1;
  }

  @Override
  public Z next() {
    if (!mComplement) {
      return Z.valueOf(choose(Integer.MAX_VALUE));
    }
    int candidate = nextClearBit(Math.incrementExact(mMissing));
    while (mCandidate <= candidate) {
      while (choose(candidate) >= 0) {
        // Consume all chosen parts that can contribute to this sum.
      }
      candidate = nextClearBit(candidate);
    }
    mMissing = candidate;
    return Z.valueOf(candidate);
  }
}
