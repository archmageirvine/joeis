package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198729 Decimal expansion of the absolute minimum of sin(x)+sin(2x)+sin(3x)+sin(4x).
 * @author Gregory Morse
 */
public class A198729 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198729() {
    super(1, 4, 1, 0, false);
  }
}
