package irvine.oeis.a388;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A388059 Smallest multiple of n that does not contain the digit 1 in its decimal representation.
 * @author Gregory Morse
 */
public class A388059 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A388059() {
    super(1, Mode.ANY, 0b1111111101, false);
  }
}
