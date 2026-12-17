package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198672 Decimal expansion of the least x&gt;0 that gives the absolute minimum of cos(x)+cos(2x)+cos(3x)+cos(4x).
 * @author Gregory Morse
 */
public class A198672 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198672() {
    super(1, 4, 0, 1, true);
  }
}
