package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198742 Decimal expansion of the least x&gt;0 that gives the absolute minimum of f(x)+f(2x)+f(3x)+f(4x)+f(5x), where f(x)=sin(x)+cos(x).
 * @author Gregory Morse
 */
public class A198742 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198742() {
    super(1, 5, 1, 1, true);
  }
}
