package irvine.oeis.a046;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A046156 Limit set for operation of repeatedly replacing a number with the sum of the cubes of its digits.
 * @author Georg Fischer
 */
public class A046156 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A046156() {
    super(1, 3, Selection.ALL);
  }
}
