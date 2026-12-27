package irvine.oeis.a191;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A191872 a(n) is the smallest multiple of n such that the sum of the square of the decimal digits of a(n) is divisible by n.
 * @author Gregory Morse
 */
public class A191872 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A191872() {
    super(1, Mode.MOD_SQUARES);
  }
}
