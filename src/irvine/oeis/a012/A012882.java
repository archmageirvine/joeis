package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012882 Expansion of e.g.f.: exp(sech(x)*arctanh(x))=1+x+1/2!*x^2-3/4!*x^4+20/5!*x^5+165/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012882 extends EgfSequence {

  /** Construct the sequence. */
  public A012882() {
    super(0, "exp((sech(x)*atanh(x)))");
  }
}
