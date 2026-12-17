package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012875 Expansion of e.g.f.: arctanh(sech(x)*log(x+1))=x-1/2!*x^2+1/3!*x^3-12/4!*x^4+63/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012875 extends EgfSequence {

  /** Construct the sequence. */
  public A012875() {
    super(0, "atanh((sech(x)*log(1+x)))");
  }
}
