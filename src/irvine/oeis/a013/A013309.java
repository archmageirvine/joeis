package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013309 Expansion of e.g.f.: exp(exp(x)-cos(x))=1+x+3/2!*x^2+8/3!*x^3+29/4!*x^4+112/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013309 extends EgfSequence {

  /** Construct the sequence. */
  public A013309() {
    super(0, "exp((exp(x)-cos(x)))");
  }
}
