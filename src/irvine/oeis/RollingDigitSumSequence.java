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
    for (final char c : Integer.toString(sum).toCharArray()) {
      final int digit = c - '0';
      mSum += digit - mDigits[mHead];
      mDigits[mHead] = digit;
      mHead = (mHead + 1) % mDigits.length;
    }
    return Z.valueOf(sum);
  }
}
