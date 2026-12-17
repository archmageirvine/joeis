package irvine.oeis.a226;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A226970 Fixed points for the operation of repeatedly replacing a number with the sum of the ninth powers of its digits.
 * @author Georg Fischer
 */
public class A226970 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A226970() {
    super(1, 9, Selection.FIXED);
  }
}
