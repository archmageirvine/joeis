package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198731 Decimal expansion of the absolute minimum of sin(x)+sin(2x)+sin(3x)+sin(4x)+sin(5x).
 * @author Gregory Morse
 */
public class A198731 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198731() {
    super(1, 5, 1, 0, false);
  }
}
