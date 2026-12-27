package irvine.oeis.a334;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A334914 Least positive multiple of n that when written in base 10 uses only 0's, 1's, 2's and 3's.
 * @author Gregory Morse
 */
public class A334914 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A334914() {
    super(1, Mode.ANY, 0b1111, false);
  }
}
