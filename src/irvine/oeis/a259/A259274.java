package irvine.oeis.a259;

import irvine.oeis.gf.AlternatingGeometricProduct;

/**
 * A259274 G.f.: A(x) = exp( Sum_{n&gt;=1} 4^n * x^n/(n*(1+x^n)) ).
 * @author Gregory Morse
 */
public class A259274 extends AlternatingGeometricProduct {

  /** Construct the sequence. */
  public A259274() {
    super(4);
  }
}
