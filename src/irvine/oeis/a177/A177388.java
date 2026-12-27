package irvine.oeis.a177;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A177388 O.g.f.: Sum_{n&gt;=0} Product_{k=1..n} sin(k*arcsin(2x)).
 * @author Gregory Morse
 */
public class A177388 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A177388() {
    super(Factor.SIN, false, true);
  }
}
