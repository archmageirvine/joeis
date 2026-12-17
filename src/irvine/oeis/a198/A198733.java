package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198733 Decimal expansion of the absolute minimum of sin(x)+sin(2x)+sin(3x)+sin(4x)+sin(5x)+sin(6x).
 * @author Gregory Morse
 */
public class A198733 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198733() {
    super(1, 6, 1, 0, false);
  }
}
