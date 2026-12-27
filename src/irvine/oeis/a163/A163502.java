package irvine.oeis.a163;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A163502 a(n) is the smallest number which is divisible by n, is not equal to n and its digital sum is also divisible by n.
 * @author Gregory Morse
 */
public class A163502 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A163502() {
    super(1, Mode.MOD_SUM, 0b1111111111, true);
  }
}
