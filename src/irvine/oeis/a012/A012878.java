package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012878 E.g.f.: exp(sech(x)*arcsin(x))=1+x+1/2!*x^2-1/3!*x^3-7/4!*x^4+5/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012878 extends EgfSequence {

  /** Construct the sequence. */
  public A012878() {
    super(0, "exp((sech(x)*asin(x)))");
  }
}
