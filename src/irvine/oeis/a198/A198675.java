package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198675 Decimal expansion of the absolute minimum of cos(x)+cos(2x)+cos(3x)+cos(4x)+cos(5x)+cos(6x).
 * @author Gregory Morse
 */
public class A198675 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198675() {
    super(1, 6, 0, 1, false);
  }
}
