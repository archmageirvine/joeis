package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013456 Expansion of e.g.f.: exp(tan(x)-arctanh(x))=1-8/5!*x^5-448/7!*x^7-32384/9!*x^9+8064/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013456 extends EgfSequence {

  /** Construct the sequence. */
  public A013456() {
    super(0, "exp((tan(x)-atanh(x)))");
  }
}
