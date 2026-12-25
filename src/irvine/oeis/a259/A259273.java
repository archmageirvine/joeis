package irvine.oeis.a259;

import irvine.oeis.gf.AlternatingGeometricProduct;

/**
 * A259273 G.f.: A(x) = exp( Sum_{n&gt;=1} 3^n * x^n/(n*(1+x^n)) ).
 * @author Gregory Morse
 */
public class A259273 extends AlternatingGeometricProduct {

  /** Construct the sequence. */
  public A259273() {
    super(3);
  }
}
