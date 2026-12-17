package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198735 Decimal expansion of the absolute minimum of f(x)+f(2x), where f(x)=sin(x)+cos(x).
 * @author Gregory Morse
 */
public class A198735 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198735() {
    super(1, 2, 1, 1, false);
  }
}
