package irvine.oeis.a269;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A269332 Smallest multiple of n whose sum of digits is greater than n.
 * @author Gregory Morse
 */
public class A269332 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A269332() {
    super(1, Mode.SUM_GREATER);
  }
}
