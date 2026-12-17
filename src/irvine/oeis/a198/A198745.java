package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198745 Decimal expansion of the absolute minimum of f(x)+f(2x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198745 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198745() {
    super(1, 2, 1, -1, false);
  }
}
