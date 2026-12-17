package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013338 Expansion of e.g.f.: sec(exp(x)-sec(x))=1+1/2!*x^2+9/4!*x^4-20/5!*x^5+177/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013338 extends EgfSequence {

  /** Construct the sequence. */
  public A013338() {
    super(0, "sec((exp(x)-sec(x)))");
  }
}
