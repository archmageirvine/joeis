package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013337 E.g.f.: cosh(exp(x)-sec(x))=1+1/2!*x^2+5/4!*x^4-20/5!*x^5+37/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013337 extends EgfSequence {

  /** Construct the sequence. */
  public A013337() {
    super(0, "cosh((exp(x)-sec(x)))");
  }
}
