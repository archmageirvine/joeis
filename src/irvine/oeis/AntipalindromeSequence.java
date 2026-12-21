package irvine.oeis;

import irvine.math.z.Z;

/**
 * Positive numbers whose digits in a given base equal their reversed complements.
 * @author Gregory Morse
 */
public class AntipalindromeSequence extends Sequence1 {

  private final int mBase;
  private int mWidth = 0;
  private Z mPrefix = Z.ZERO;
  private Z mLimit = Z.ZERO;

  /**
   * Construct the sequence.
   * @param base digit base (at least 2)
   */
  public AntipalindromeSequence(final int base) {
    mBase = base;
  }

  @Override
  public Z next() {
    if (mPrefix.equals(mLimit)) {
      mWidth += 2 - (mBase & 1);
      final int half = mWidth / 2;
      mPrefix = half == 0 ? Z.ZERO : Z.valueOf(mBase).pow(half - 1);
      mLimit = Z.valueOf(mBase).pow(half);
    }
    Z digits = mPrefix;
    Z result = mPrefix;
    if ((mWidth & 1) != 0) {
      result = result.multiply(mBase).add((mBase - 1) / 2);
    }
    for (int k = 0; k < mWidth / 2; ++k) {
      final Z[] qr = digits.divideAndRemainder(Z.valueOf(mBase));
      result = result.multiply(mBase).add(mBase - 1 - qr[1].intValueExact());
      digits = qr[0];
    }
    mPrefix = mPrefix.add(1);
    return result;
  }
}
