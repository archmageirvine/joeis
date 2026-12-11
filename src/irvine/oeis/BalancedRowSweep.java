package irvine.oeis;

import java.util.function.IntPredicate;

/**
 * Cell-wise transfer of a normalized strip frontier with a one-cell diagonal lag.
 * @author Gregory Morse
 */
final class BalancedRowSweep {
  private final int mK;
  private final int mTypes;
  private final int[] mPowers;
  private final int[] mVertical;
  private final int[][] mCross;
  private final int[][] mRotations;
  private final boolean mLag;

  BalancedRowSweep(final int k, final int types, final int[] vertical, final int[][] cross) {
    mK = k;
    mTypes = types;
    mVertical = vertical;
    mCross = cross;
    mPowers = new int[k];
    mRotations = new int[k][];
    boolean lag = false;
    final int all = (1 << k) - 1;
    int scale = 1;
    for (int j = 0; j < k; ++j) {
      lag |= cross[0][j] != all;
      if (j > 0) {
        mPowers[j] = scale;
        scale *= k;
      }
    }
    mLag = lag;
  }

  boolean usesLag() {
    return mLag;
  }

  private int label(final int code, final int row) {
    return row == 0 ? 0 : (code / mPowers[row]) % mK;
  }

  private int rotate(final int code, final int by) {
    if (by == 0) {
      return code;
    }
    if (mRotations[by] == null) {
      mRotations[by] = new int[mTypes];
    }
    final int[] cache = mRotations[by];
    if (cache[code] == 0) {
      int mapped = 0;
      for (int r = mK - 1; r > 0; --r) {
        mapped = mapped * mK + (label(code, r) + mK - by) % mK;
      }
      cache[code] = mapped + 1;
    }
    return cache[code] - 1;
  }

  private final class Step {
    private final int mBits;
    private final int mAllBits;
    private final long mDigits;
    private final long mLimit;
    private final long mGuard;
    private final long[] mMasks;

    private Step(final int bits, final long limit, final long guard) {
      mBits = bits;
      mAllBits = bits * mK;
      mDigits = (1L << mAllBits) - 1;
      mLimit = limit;
      mGuard = guard;
      mMasks = new long[mK];
      for (int s = 1; s < mK; ++s) {
        mMasks[s] = (1L << (s * bits)) - 1;
      }
    }

    private long key(final int frontier, final long used) {
      return ((long) frontier << mAllBits) | used;
    }

    private boolean fits(final long used) {
      return ((mLimit - used) & mGuard) == mGuard;
    }

    private void first(final PackedStripLayer from, final PackedStripLayer to) {
      for (int i = 0; i < from.capacity(); ++i) {
        final long e = from.key(i);
        if (e != 0) {
          final long used = e & mDigits;
          final int code = (int) (e >>> mAllBits);
          int choices = mCross[1][0] & mCross[2][label(code, 1)];
          while (choices != 0) {
            final int s = Integer.numberOfTrailingZeros(choices);
            choices &= choices - 1;
            final long rotated = ((used >>> (s * mBits)) | ((used & mMasks[s]) << ((mK - s) * mBits))) + 1;
            if (fits(rotated)) {
              final int front = rotate(code, s);
              final int shifted = mLag ? front * mK + (mK - s) % mK : front;
              to.add(key(shifted, rotated), from.value(i));
            }
          }
        }
      }
    }

    private void row(final PackedStripLayer from, final PackedStripLayer to, final int r, final IntPredicate allow) {
      final boolean carry = mLag && r < mK - 1;
      for (int i = 0; i < from.capacity(); ++i) {
        final long e = from.key(i);
        if (e != 0) {
          final long used = e & mDigits;
          final int frontier = (int) (e >>> mAllBits);
          final int code = mLag ? frontier / mK : frontier;
          final int old = label(code, r);
          int choices = mVertical[label(code, r - 1)] & mCross[1][old];
          if (mLag) {
            choices &= mCross[0][frontier % mK];
          }
          if (r + 1 < mK) {
            choices &= mCross[2][label(code, r + 1)];
          }
          while (choices != 0) {
            final int value = Integer.numberOfTrailingZeros(choices);
            choices &= choices - 1;
            final long total = used + (1L << (value * mBits));
            if (fits(total)) {
              final int next = code + (value - old) * mPowers[r];
              if (allow == null || allow.test(next)) {
                to.add(key(carry ? next * mK + old : next, total), from.value(i));
              }
            }
          }
        }
      }
    }
  }

  void advance(final PackedStripLayer from, final PackedStripLayer to, final PackedStripLayer scratchA, final PackedStripLayer scratchB,
               final int bits, final long limit, final long guard, final IntPredicate allow) {
    final Step step = new Step(bits, limit, guard);
    scratchA.clear();
    step.first(from, scratchA);
    PackedStripLayer current = scratchA;
    for (int r = 1; r < mK; ++r) {
      final boolean last = r == mK - 1;
      final PackedStripLayer dest = last ? to : current == scratchA ? scratchB : scratchA;
      dest.clear();
      step.row(current, dest, r, last ? allow : null);
      current = dest;
    }
  }
}
