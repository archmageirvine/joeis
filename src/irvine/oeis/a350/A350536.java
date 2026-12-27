package irvine.oeis.a350;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A350536 a(n) is the smallest proper multiple of 2n+1 which contains only odd digits, or -1 if no such multiple exists.
 * @author Gregory Morse
 */
public class A350536 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A350536() {
    super(0, Mode.ANY, 0b1010101010, true);
  }

  @Override
  protected int modulus(final int n) {
    return Math.addExact(Math.multiplyExact(2, n), 1);
  }
}
