package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198749 Decimal expansion of the absolute minimum of f(x)+f(2x)+f(3x)+f(4x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198749 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198749() {
    super(1, 4, 1, -1, false);
  }
}
