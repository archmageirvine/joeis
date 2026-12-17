package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198740 Decimal expansion of the least x&gt;0 that gives the absolute minimum of f(x)+f(2x)+f(3x)+f(4x), where f(x)=sin(x)+cos(x).
 * @author Gregory Morse
 */
public class A198740 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198740() {
    super(1, 4, 1, 1, true);
  }
}
