package irvine.oeis.a124;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A124068 Fixed points for operation of repeatedly replacing a number with the sum of the seventh power of its digits.
 * @author Georg Fischer
 */
public class A124068 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A124068() {
    super(1, 7, Selection.FIXED);
  }
}
