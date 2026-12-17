package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198674 Decimal expansion of the least x&gt;0 that gives the absolute minimum of cos(x)+cos(2x)+cos(3x)+cos(4x)+cos(5x).
 * @author Gregory Morse
 */
public class A198674 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198674() {
    super(0, 5, 0, 1, true);
  }
}
