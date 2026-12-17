package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198750 Decimal expansion of the least x&gt;0 that gives the absolute minimum of f(x)+f(2x)+f(3x)+f(4x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198750 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198750() {
    super(1, 4, 1, -1, true);
  }
}
