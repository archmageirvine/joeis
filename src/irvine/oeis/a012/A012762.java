package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012762 Expansion of e.g.f.: sec(cosh(x)*log(x+1))=1+1/2!*x^2-3/3!*x^3+28/4!*x^4-160/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012762 extends EgfSequence {

  /** Construct the sequence. */
  public A012762() {
    super(0, "sec((cosh(x)*log(1+x)))");
  }
}
