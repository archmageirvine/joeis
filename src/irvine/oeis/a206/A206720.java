package irvine.oeis.a206;

import irvine.oeis.gf.OddGeometricCompositions;

/**
 * A206720 G.f.: A(x) = x/(1-x) o x/(1-x^3) o x/(1-x^5) o x/(1-x^7) o..., a composition of functions x/(1-x^(2*n-1)) for n=1,2,3,...
 * @author Gregory Morse
 */
public class A206720 extends OddGeometricCompositions {

  /** Construct the sequence. */
  public A206720() {
    super(false);
  }
}
