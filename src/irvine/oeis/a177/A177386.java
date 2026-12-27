package irvine.oeis.a177;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A177386 O.g.f.: Sum_{n&gt;=0} Product_{k=1..n} sinh(k*arcsinh(2x)).
 * @author Gregory Morse
 */
public class A177386 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A177386() {
    super(Factor.SINH, false, true);
  }
}
