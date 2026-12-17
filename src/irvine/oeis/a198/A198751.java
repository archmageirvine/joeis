package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198751 Decimal expansion of the absolute minimum of f(x)+f(2x)+f(3x)+f(4x)+f(5x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198751 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198751() {
    super(1, 5, 1, -1, false);
  }
}
