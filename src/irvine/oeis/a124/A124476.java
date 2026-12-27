package irvine.oeis.a124;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A124476 Smallest multiple of A047201(n) (i.e., numbers not divisible by 5) with only digits 6 and 7.
 * @author Gregory Morse
 */
public class A124476 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A124476() {
    super(1, Mode.CONTAINS_SIX_AND_SEVEN, 0b0011000000, false);
  }

  @Override
  protected int modulus(final int n) {
    return Math.addExact(n, (n - 1) / 4);
  }
}
