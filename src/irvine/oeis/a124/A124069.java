package irvine.oeis.a124;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A124069 Fixed points for operation of repeatedly replacing a number with the sum of the eighth power of its digits.
 * @author Georg Fischer
 */
public class A124069 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A124069() {
    super(1, 8, Selection.FIXED);
  }
}
