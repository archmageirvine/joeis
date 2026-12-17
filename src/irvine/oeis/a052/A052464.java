package irvine.oeis.a052;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A052464 Fixed points for operation of repeatedly replacing a number with the sum of the fifth power of its digits.
 * @author Georg Fischer
 */
public class A052464 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A052464() {
    super(1, 5, Selection.FIXED);
  }
}
