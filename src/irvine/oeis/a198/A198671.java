package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198671 Decimal expansion of the absolute minimum of cos(x)+cos(2x)+cos(3x)+cos(4x).
 * @author Gregory Morse
 */
public class A198671 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198671() {
    super(1, 4, 0, 1, false);
  }
}
