package irvine.oeis;

import irvine.math.z.Z;

/**
 * Sum of the specified number of trailing decimal digits of the preceding terms.
 * @author Gregory Morse
 */
public class RollingDigitSumSequence extends Sequence1 {
  private final int[] mDigits;
  private final int mSeed;
  private int mN = 0;
  private int mHead = 0;
  private int mSum = 0;

  /**
   * Construct the sequence, starting with zeros and a final nonzero seed digit.
   * @param width number of trailing digits
   * @param seed the digit at index width
   */
  protected RollingDigitSumSequence(final int width, final int seed) {
    mDigits = new int[width];
    mSeed = seed;
  }

  @Override
  public Z next() {
    if (mN < mDigits.length) {
      if (++mN < mDigits.length) {
        return Z.ZERO;
      }
      mDigits[mDigits.length - 1] = mSeed;
      mSum = mSeed;
      return Z.valueOf(mSeed);
    }
    final int sum = mSum;
    append(sum);
    return Z.valueOf(sum);
  }

  private void append(final int value) {
    if (value >= 10) {
      append(value / 10);
    }
    final int digit = value % 10;
    mSum += digit - mDigits[mHead];
    mDigits[mHead] = digit;
    mHead = (mHead + 1) % mDigits.length;
  }

  private boolean matches(final int[] digits) {
    int pos = mHead;
    for (final int digit : digits) {
      if (digit != mDigits[pos]) {
        return false;
      }
      if (++pos == mDigits.length) {
        pos = 0;
      }
    }
    return true;
  }

  /**
   * Find the eventual period in terms using Brent's cycle detection.
   * @param width number of trailing digits
   * @param seed initial nonzero digit
   * @return length of the cycle
   */
  public static Z period(final int width, final int seed) {
    final RollingDigitSumSequence seq = new RollingDigitSumSequence(width, seed);
    for (int k = 0; k < width; ++k) {
      seq.next();
    }
    final int[] digits = new int[width];
    for (long block = 1; ; block = Math.multiplyExact(2, block)) {
      // Store digits in chronological order, independent of the ring buffer head.
      for (int k = 0; k < width; ++k) {
        digits[k] = seq.mDigits[(seq.mHead + k) % width];
      }
      for (long k = 1; k <= block; ++k) {
        seq.append(seq.mSum);
        if (seq.matches(digits)) {
          return Z.valueOf(k);
        }
      }
    }
  }
}
