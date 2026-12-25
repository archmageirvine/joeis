package irvine.oeis.a259;

import irvine.oeis.gf.AlternatingGeometricProduct;

/**
 * A259275 G.f.: A(x) = exp( Sum_{n&gt;=1} 5^n * x^n/(n*(1+x^n)) ).
 * @author Gregory Morse
 */
public class A259275 extends AlternatingGeometricProduct {

  /** Construct the sequence. */
  public A259275() {
    super(5);
  }
}
