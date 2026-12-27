package irvine.oeis.a350;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A350538 a(n) is the smallest proper multiple of n which contains only even digits.
 * @author Gregory Morse
 */
public class A350538 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A350538() {
    super(1, Mode.ANY, 0b0101010101, true);
  }
}
