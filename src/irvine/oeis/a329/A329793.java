package irvine.oeis.a329;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A329793 Smallest positive multiple of n that contains only the digits 1,2,3,4,5, or -1 if no such multiple exists.
 * @author Gregory Morse
 */
public class A329793 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A329793() {
    super(0, Mode.ANY, 0b0000111110, false);
  }
}
