package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198737 Decimal expansion of the absolute minimum of f(x)+f(2x)+f(3x), where f(x)=sin(x)+cos(x).
 * @author Gregory Morse
 */
public class A198737 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198737() {
    super(1, 3, 1, 1, false);
  }
}
