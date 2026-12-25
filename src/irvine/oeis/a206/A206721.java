package irvine.oeis.a206;

import irvine.oeis.gf.OddGeometricCompositions;

/**
 * A206721 G.f.: A(x) = ...o x/(1-x^7) o x/(1-x^5) o x/(1-x^3) o x/(1-x), a composition of functions x/(1-x^(2*n-1)) for n=...3,2,1.
 * @author Gregory Morse
 */
public class A206721 extends OddGeometricCompositions {

  /** Construct the sequence. */
  public A206721() {
    super(true);
  }
}
