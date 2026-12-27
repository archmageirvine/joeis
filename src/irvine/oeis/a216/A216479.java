package irvine.oeis.a216;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A216479 a(n) is the least multiple of n which uses only the digit 1, or a(n) = -1 if no such multiple exists.
 * @author Gregory Morse
 */
public class A216479 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A216479() {
    super(1, Mode.ANY, 0b0000000010, false);
  }
}
