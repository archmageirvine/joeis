package irvine.oeis.a072;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A072884 3rd-order digital invariants: the sum of the cubes of the digits of n equals some number k and the sum of the cubes of the digits of k equals n.
 * @author Georg Fischer
 */
public class A072884 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A072884() {
    super(1, 3, Selection.PAIR);
  }
}
