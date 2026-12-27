package irvine.oeis.a177;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A177385 E.g.f.: Sum_{n&gt;=0} Product_{k=1..n} sinh(k*x).
 * @author Gregory Morse
 */
public class A177385 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A177385() {
    super(Factor.SINH, false, false);
  }
}
