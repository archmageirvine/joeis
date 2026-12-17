package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198748 Decimal expansion of the least x&gt;0 that gives the absolute minimum of f(x)+f(2x)+f(3x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198748 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198748() {
    super(1, 3, 1, -1, true);
  }
}
