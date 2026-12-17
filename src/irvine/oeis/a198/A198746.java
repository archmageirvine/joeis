package irvine.oeis.a198;

import irvine.oeis.cons.TrigonometricSumMinimum;

/**
 * A198746 Decimal expansion of the least x&gt;0 that gives the absolute minimum of f(x)+f(2x), where f(x)=sin(x)-cos(x).
 * @author Gregory Morse
 */
public class A198746 extends TrigonometricSumMinimum {

  /** Construct the sequence. */
  public A198746() {
    super(1, 2, 1, -1, true);
  }
}
