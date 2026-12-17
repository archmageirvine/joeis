package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012406 Expansion of e.g.f.: sec(arctan(x)*log(x+1))=1+12/4!*x^4-60/5!*x^5+90/6!*x^6-420/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012406 extends EgfSequence {

  /** Construct the sequence. */
  public A012406() {
    super(0, "sec((atan(x)*log(1+x)))");
  }
}
