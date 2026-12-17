package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198677 Decimal expansion of the absolute minimum of sin(x)+sin(2x).
 * @author Gregory Morse
 */
public class A198677 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198677() {
    super(1, 2, 1, 0, false);
  }
}
