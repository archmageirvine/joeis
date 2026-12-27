package irvine.oeis.a223;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A223474 Least positive multiple of n that when written in base 10 has digits in nonincreasing order.
 * @author Gregory Morse
 */
public class A223474 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A223474() {
    super(1, Mode.DECREASING);
  }
}
