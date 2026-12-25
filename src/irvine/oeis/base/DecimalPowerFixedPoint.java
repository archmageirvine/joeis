package irvine.oeis.base;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Digits, least significant first, of the decimal fixed point of x -&gt; base^x.
 * @author Gregory Morse
 */
public class DecimalPowerFixedPoint extends Sequence0 {
  private final BigInteger mBase;
  private BigInteger mValue = BigInteger.ZERO;
  private BigInteger mPlace = BigInteger.ONE;
  private BigInteger mModulus;
  private BigInteger mResidue;
  private BigInteger mStep;
  private int mDigits = 0;
  private int mPrecision = 2;

  /**
   * Choose the base, which must have a unique two-digit fixed point.
   * @param base power base
   */
  protected DecimalPowerFixedPoint(final int base) {
    mBase = BigInteger.valueOf(base);
    final BigInteger hundred = BigInteger.valueOf(100);
    BigInteger power = BigInteger.ONE;
    for (int k = 0; k < 100; ++k) {
      if (power.intValue() == k) {
        if (mValue.signum() != 0) {
          throw new IllegalArgumentException("Nonunique fixed point modulo 100");
        }
        mValue = BigInteger.valueOf(k);
      }
      power = power.multiply(mBase).mod(hundred);
    }
    if (mValue.signum() == 0) {
      throw new IllegalArgumentException("No fixed point modulo 100");
    }
  }

  @Override
  public Z next() {
    final BigInteger digit;
    if (mDigits < 2) {
      digit = mValue.divide(mPlace).mod(BigInteger.TEN);
    } else {
      if (mDigits == mPrecision) {
        // Grow the working precision in blocks; reuse both powers within a block.
        mPrecision = Math.addExact(mPrecision, Math.max(2, mPrecision / 2));
        mModulus = BigInteger.TEN.pow(mPrecision);
        final BigInteger exponent = mValue.compareTo(BigInteger.valueOf(mPrecision)) < 0
          ? mValue.add(mModulus) : mValue;
        mResidue = mBase.modPow(exponent, mModulus);
        mStep = mBase.modPow(mPlace, mModulus);
      }
      // For k >= 2, base^(10^k) is 1 modulo each coprime factor of
      // 10^(k+1); the other factors are already saturated. Thus the
      // next digit does not depend on the unknown higher exponent digits.
      digit = mResidue.divide(mPlace).mod(BigInteger.TEN);
      if (digit.signum() != 0) {
        mValue = mValue.add(mPlace.multiply(digit));
        mResidue = mResidue.multiply(mStep.modPow(digit, mModulus)).mod(mModulus);
      }
      mStep = mStep.modPow(BigInteger.TEN, mModulus);
    }
    mPlace = mPlace.multiply(BigInteger.TEN);
    ++mDigits;
    return Z.valueOf(digit.intValue());
  }
}
