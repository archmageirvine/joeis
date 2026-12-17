package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012511 Expansion of e.g.f.: arcsin(sinh(x)*log(x+1))=2/2!*x^2-3/3!*x^3+12/4!*x^4-40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012511 extends EgfSequence {

  /** Construct the sequence. */
  public A012511() {
    super(0, "asin((sinh(x)*log(1+x)))");
  }
}
