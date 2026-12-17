package irvine.oeis.a046;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A046197 Fixed points for operation of repeatedly replacing a number with the sum of the cubes of its digits.
 * @author Georg Fischer
 */
public class A046197 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A046197() {
    super(1, 3, Selection.FIXED);
  }
}
