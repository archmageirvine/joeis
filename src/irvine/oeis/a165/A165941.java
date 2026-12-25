package irvine.oeis.a165;

import irvine.oeis.gf.AlternatingGeometricProduct;

/**
 * A165941 G.f.: A(x) = exp( Sum_{n&gt;=1} 2^n * x^n/(n*(1+x^n)) ).
 * @author Gregory Morse
 */
public class A165941 extends AlternatingGeometricProduct {

  /** Construct the sequence. */
  public A165941() {
    super(2);
  }
}
