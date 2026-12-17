package irvine.oeis.a307;

import irvine.oeis.gf.GeometricFactorLogarithm;

/**
 * A307674 L.g.f.: log(Product_{k&gt;=1} 1/(1 - x^k/(1 - x))) = Sum_{k&gt;=1} a(k)*x^k/k.
 * @author Gregory Morse
 */
public class A307674 extends GeometricFactorLogarithm {

  /** Construct the sequence. */
  public A307674() {
    super(false, false);
  }
}
