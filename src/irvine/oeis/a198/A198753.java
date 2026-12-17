package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198753 Decimal expansion of the absolute minimum of f(x)+f(2x)+f(3x)+f(4x)+f(5x)+f(6x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198753 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198753() {
    super(1, 6, 1, -1, false);
  }
}
