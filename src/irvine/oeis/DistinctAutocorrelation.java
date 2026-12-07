package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts words with distinct aperiodic autocorrelations.
 * @author Gregory Morse
 */
public final class DistinctAutocorrelation {

  private DistinctAutocorrelation() { }

  /**
   * Count words with pairwise distinct autocorrelations at lags 0 through length - 1.
   * @param length length of the words
   * @param minimum smallest allowed digit
   * @param maximum largest allowed digit
   * @return the number of words
   */
  public static Z count(final int length, final int minimum, final int maximum) {
    if (length < 1 || minimum < 0 || maximum < minimum) {
      throw new IllegalArgumentException();
    }
    final long colors = (long) maximum - minimum + 1;
    if (length == 1) {
      return Z.valueOf(colors);
    }
    if (length == 2) {
      return Z.valueOf(colors).square().subtract(minimum == 0 ? 1 : 0);
    }
    if (colors == 1) {
      return maximum == 0 ? Z.ZERO : Z.ONE;
    }
    Math.multiplyExact(length, (long) maximum * maximum);
    final Counter count = new Counter(length, minimum, maximum);
    count.search(0, true);
    return count.mCount.add(count.mSmall);
  }

  private static final class Counter {
    private final int mLength;
    private final int mMin;
    private final int mMax;
    private final int mFree;
    private final int[] mWord;
    private final int[] mOrder;
    private final long[] mConstant;
    private final long[] mCoefficient;
    private final int[] mForbidden;
    private long mSmall;
    private Z mCount = Z.ZERO;

    private Counter(final int length, final int minimum, final int maximum) {
      mLength = length;
      mMin = minimum;
      mMax = maximum;
      mFree = length / 2;
      mWord = new int[length];
      mOrder = new int[length - 1];
      for (int k = 0; k < mOrder.length; ++k) {
        mOrder[k] = (k & 1) == 0 ? k / 2 : length - 1 - k / 2;
      }
      mConstant = new long[length];
      mCoefficient = new long[length];
      mForbidden = (long) maximum - minimum < Long.SIZE ? null : new int[Math.multiplyExact(length - 1, length - 2) / 2];
    }

    private void update(final int at, final int p, final int digit) {
      for (int j = 0; j < at; ++j) {
        final int q = mOrder[j];
        mConstant[Math.abs(p - q)] += (long) digit * mWord[q];
      }
      mCoefficient[Math.abs(p - mFree)] += digit;
    }

    private boolean distinctLargest(final int lag) {
      for (int j = lag + 1; j < mLength; ++j) {
        if (mConstant[j] == mConstant[lag]) {
          return false;
        }
      }
      return true;
    }

    private void search(final int at, final boolean symmetric) {
      if (at == mOrder.length) {
        finish(symmetric);
        return;
      }
      final int p = mOrder[at];
      final boolean left = (at & 1) == 0;
      final int previous = left ? mMin : mWord[mOrder[at - 1]];
      final int lower = symmetric ? previous : mMin;
      for (long d = lower; d <= mMax; ++d) {
        final int digit = (int) d;
        mWord[p] = digit;
        update(at, p, digit);
        // After choosing both end blocks of size s, lags n-s..n-1
        // have no unassigned terms.
        if (left || distinctLargest(mLength - (at + 1) / 2)) {
          search(at + 1, symmetric && (left || digit == previous));
        }
        update(at, p, -digit);
      }
    }

    private void finish(final boolean symmetric) {
      final boolean middlePair = symmetric && (mLength & 1) == 0;
      final int lower = middlePair ? mWord[mFree - 1] : mMin;
      long mask = 0;
      int used = 0;
      boolean forbidLower = false;
      // For a nonzero word, its squared norm (lag zero) is strictly
      // larger than each positive-lag correlation by Cauchy-Schwarz
      // applied to the zero-padded shifts. At length at least three,
      // the zero word is already excluded by lags one and two.
      for (int i = 1; i < mLength - mOrder.length / 2; ++i) {
        for (int j = i + 1; j < mLength; ++j) {
          final long slope = mCoefficient[i] - mCoefficient[j];
          final long constant = mConstant[j] - mConstant[i];
          if (slope == 0) {
            if (constant == 0) {
              return;
            }
          } else if (constant % slope == 0) {
            final long d = constant / slope;
            if (d >= lower && d <= mMax) {
              forbidLower |= d == lower;
              if (mForbidden == null) {
                mask |= 1L << (d - lower);
              } else {
                int k = 0;
                while (k < used && mForbidden[k] != d) {
                  ++k;
                }
                if (k == used) {
                  mForbidden[used++] = (int) d;
                }
              }
            }
          }
        }
      }
      final long allowed = (long) mMax - lower + 1 - used - Long.bitCount(mask);
      final long contribution = symmetric ? (middlePair ? 2 * allowed - (forbidLower ? 0 : 1) : allowed) : 2 * allowed;
      if (mSmall > Long.MAX_VALUE - contribution) {
        mCount = mCount.add(mSmall);
        mSmall = 0;
      }
      mSmall += contribution;
    }
  }
}
