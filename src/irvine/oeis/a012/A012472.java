package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012472 Expansion of e.g.f.: sec(cos(x)*log(x+1))=1+1/2!*x^2-3/3!*x^3+4/4!*x^4-40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012472 extends EgfSequence {

  /** Construct the sequence. */
  public A012472() {
    super(0, "sec((cos(x)*log(1+x)))");
  }
}
