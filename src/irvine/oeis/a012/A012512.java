package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012512 Expansion of e.g.f.: tan(sinh(x)*log(x+1))=2/2!*x^2-3/3!*x^3+12/4!*x^4-40/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012512 extends EgfSequence {

  /** Construct the sequence. */
  public A012512() {
    super(0, "tan((sinh(x)*log(1+x)))");
  }
}
