package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198670 Decimal expansion of the least x&gt;0 that gives the absolute minimum of cos(x)+cos(2x)+cos(3x).
 * @author Gregory Morse
 */
public class A198670 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198670() {
    super(1, 3, 0, 1, true);
  }
}
