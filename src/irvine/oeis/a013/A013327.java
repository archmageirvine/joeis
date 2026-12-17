package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013327 Expansion of e.g.f.: exp(exp(x)-sec(x))=1+x+1/2!*x^2+2/3!*x^3+1/4!*x^4-8/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013327 extends EgfSequence {

  /** Construct the sequence. */
  public A013327() {
    super(0, "exp((exp(x)-sec(x)))");
  }
}
