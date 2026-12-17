package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198739 Decimal expansion of the absolute minimum of f(x)+f(2x)+f(3x)+f(4x), where f(x)=sin(x)+cos(x).
 * @author Gregory Morse
 */
public class A198739 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198739() {
    super(1, 4, 1, 1, false);
  }
}
