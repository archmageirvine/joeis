package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198732 Decimal expansion of the least x&gt;0 that gives the absolute minimum of sin(x)+sin(2x)+sin(3x)+sin(4x)+sin(5x).
 * @author Gregory Morse
 */
public class A198732 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198732() {
    super(1, 5, 1, 0, true);
  }
}
