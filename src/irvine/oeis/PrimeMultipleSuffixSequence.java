package irvine.oeis;

import irvine.math.z.Z;

/**
 * Repeatedly takes the least prime formed by appending a digit to a multiple of the previous term.
 * @author Gregory Morse
 */
public class PrimeMultipleSuffixSequence extends Sequence1 {
  private final int mDigit;
  private Z mA;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param seed first prime
   * @param digit appended digit
   */
  protected PrimeMultipleSuffixSequence(final int seed, final int digit) {
    mA = Z.valueOf(seed);
    mDigit = digit;
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return mA;
    }
    final Z step = mA.multiply(10);
    mA = step.add(mDigit);
    while (!mA.isProbablePrime()) {
      mA = mA.add(step);
    }
    return mA;
  }
}
