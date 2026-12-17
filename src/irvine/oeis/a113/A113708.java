package irvine.oeis.a113;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A113708 Limit set for operation of repeatedly replacing a number with the sum of the 4th power of its digits.
 * @author Georg Fischer
 */
public class A113708 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A113708() {
    super(1, 4, Selection.ALL);
  }
}
