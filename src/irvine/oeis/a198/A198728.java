package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198728 Decimal expansion of the least x&gt;0 that gives the absolute minimum of sin(x)+sin(2x)+sin(3x).
 * @author Gregory Morse
 */
public class A198728 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198728() {
    super(1, 3, 1, 0, true);
  }
}
