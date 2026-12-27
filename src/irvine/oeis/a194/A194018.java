package irvine.oeis.a194;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A194018 E.g.f.: Sum_{n&gt;=0} (1/n!) * Product_{k=1..n} sinh(k*x).
 * @author Gregory Morse
 */
public class A194018 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A194018() {
    super(Factor.SINH, true, false);
  }
}
