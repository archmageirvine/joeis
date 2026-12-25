package irvine.oeis.a259;

import irvine.oeis.gf.AlternatingGeometricProduct;

/**
 * A259276 G.f.: A(x) = exp( Sum_{n&gt;=1} 6^n * x^n/(n*(1+x^n)) ).
 * @author Gregory Morse
 */
public class A259276 extends AlternatingGeometricProduct {

  /** Construct the sequence. */
  public A259276() {
    super(6);
  }
}
