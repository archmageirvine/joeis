package irvine.oeis.a072;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A072896 5th-order digital invariants: the sum of the 5th powers of the digits of n equals some number k and the sum of the 5th powers of the digits of k equals n.
 * @author Georg Fischer
 */
public class A072896 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A072896() {
    super(1, 5, Selection.PAIR);
  }
}
