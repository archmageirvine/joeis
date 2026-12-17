package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198679 Decimal expansion of the absolute minimum of sin(x)+sin(2x)+sin(3x).
 * @author Gregory Morse
 */
public class A198679 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198679() {
    super(1, 3, 1, 0, false);
  }
}
