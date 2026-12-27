package irvine.oeis.a177;

import irvine.oeis.gf.TrigonometricProductSums;

/**
 * A177387 E.g.f.: Sum_{n&gt;=0} Product_{k=1..n} sin(k*x).
 * @author Gregory Morse
 */
public class A177387 extends TrigonometricProductSums {

  /** Construct the sequence. */
  public A177387() {
    super(Factor.SIN, false, false);
  }
}
