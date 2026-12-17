package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198730 Decimal expansion of the least x&gt;0 that gives the absolute minimum of sin(x)+sin(2x)+sin(3x)+sin(4x).
 * @author Gregory Morse
 */
public class A198730 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198730() {
    super(1, 4, 1, 0, true);
  }
}
