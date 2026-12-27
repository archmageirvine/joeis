package irvine.oeis.a193;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A193466 E.g.f.: Sum_{n&gt;=0} x^n * Product_{k=1..n} cosh(k*x).
 * @author Gregory Morse
 */
public class A193466 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A193466() {
    super(Factor.COSH, false, false);
  }
}
