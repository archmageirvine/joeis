package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012879 Expansion of e.g.f.: exp(sech(x)*arctan(x))=1+x+1/2!*x^2-4/3!*x^3-19/4!*x^4+20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012879 extends EgfSequence {

  /** Construct the sequence. */
  public A012879() {
    super(0, "exp((sech(x)*atan(x)))");
  }
}
