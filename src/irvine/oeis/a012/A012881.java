package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012881 Expansion of e.g.f.: exp(sech(x)*arcsinh(x))=1+x+1/2!*x^2-3/3!*x^3-15/4!*x^4+5/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012881 extends EgfSequence {

  /** Construct the sequence. */
  public A012881() {
    super(0, "exp((sech(x)*asinh(x)))");
  }
}
