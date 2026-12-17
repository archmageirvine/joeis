package irvine.oeis.a052;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A052455 Fixed points for operation of repeatedly replacing a number with the sum of the fourth power of its digits.
 * @author Georg Fischer
 */
public class A052455 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A052455() {
    super(1, 4, Selection.FIXED);
  }
}
