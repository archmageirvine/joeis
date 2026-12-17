package irvine.oeis.a072;

import irvine.oeis.base.DigitPowerCycles;

/**
 * A072409 4th-order digital invariants: the sum of the 4th power of the digits of n equals some number k and the sum of the 4th power of the digits of k equals n.
 * @author Georg Fischer
 */
public class A072409 extends DigitPowerCycles {

  /** Construct the sequence. */
  public A072409() {
    super(1, 4, Selection.PAIR);
  }
}
