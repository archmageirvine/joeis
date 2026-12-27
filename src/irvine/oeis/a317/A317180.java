package irvine.oeis.a317;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A317180 a(n) is the least positive multiple of n that contains at least one digit 1 in its decimal representation.
 * @author Gregory Morse
 */
public class A317180 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A317180() {
    super(1, Mode.CONTAINS_ONE);
  }
}
