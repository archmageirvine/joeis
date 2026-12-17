package irvine.oeis.array;

import irvine.math.z.Z;

/**
 * City block matches with deadlines at the last available partner in the rectangle.
 * @author Gregory Morse
 */
public class CityBlockRectangles extends CityBlockMatches {

  private final int mMin;
  private final int mMax;

  /**
   * Construct the array by antidiagonals.
   * @param min minimum entry
   * @param max maximum entry
   */
  public CityBlockRectangles(final int min, final int max) {
    super(min, max);
    mMin = min;
    mMax = max;
  }

  private final class Step {
    private final long[] mSupply = new long[mMax + 1];
    private final long[] mSupported = new long[mMax + 1];
    private final long[] mNeed = new long[mMax + 1];
    private final long[] mClear = new long[mMax + 1];
    private long mExpire;
    private long mStarts;
    private final Step mNext;
    private final long[] mKeys;
    private final long[] mValues;

    private Step(final int width, final int size, final int pos) {
      mNext = pos + 1 < size ? new Step(width, size, pos + 1) : null;
      final int bits = Math.min(19, 2 * Math.min(pos, size - pos));
      mKeys = new long[1 << bits];
      mValues = new long[1 << bits];
      int start = 0;
      for (int z = 1; z <= mMax; ++z) {
        final int len = z * width;
        mStarts |= 1L << start;
        mSupported[z] = 1L << start;
        mNeed[z] = 1L << (start + 2 * len - 1);
        for (int other = 0; other < size; ++other) {
          if (distance(width, pos, other) == z) {
            if (other > pos) {
              mSupply[z] |= 1L << (start + other - pos - 1);
            } else {
              final long bit = 1L << (start + 2 * len + other - pos);
              mClear[z] |= bit;
              if (last(width, size, other, z) == pos) {
                mExpire |= bit;
              }
            }
          }
        }
        start += 2 * len;
      }
    }

    // The cache is bounded. An eviction only causes recomputation.
    private long count(final long state) {
      final long hash = state * 0x9E3779B97F4A7C15L;
      final int index = (int) (hash ^ (hash >>> 32)) & (mKeys.length - 1);
      if (mKeys[index] == ~state) {
        return mValues[index];
      }
      long sum = 0;
      for (int z = mMin; z <= mMax; ++z) {
        final long left = state & ~mClear[z];
        if ((left & mExpire) == 0) {
          final long need = (state & mSupported[z]) == 0 ? mNeed[z] : 0;
          if (need == 0 || mSupply[z] != 0) {
            sum += mNext == null ? 1 : mNext.count(((left & ~mStarts) >>> 1) | need | mSupply[z]);
          }
        }
      }
      mKeys[index] = ~state;
      mValues[index] = sum;
      return sum;
    }
  }

  private static int distance(final int width, final int a, final int b) {
    return Math.abs(a / width - b / width) + Math.abs(a % width - b % width);
  }

  private static int last(final int width, final int size, final int pos, final int z) {
    for (int k = size - 1; k > pos; --k) {
      if (distance(width, k, pos) == z) {
        return k;
      }
    }
    return -1;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    // Two queues of z * width bits per distance, with one bit reserved
    // for the empty cache slot. Even the unrestricted count fits in a long.
    if ((long) width * mMax * (mMax + 1) >= Long.SIZE || (long) i * j > 31 || mMax - mMin > 3) {
      return super.matrixElement(i, j);
    }
    return Z.valueOf(new Step(width, i * j, 0).count(0));
  }
}
