package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012518 E.g.f.: sech(sinh(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-450/6!*x^6+2940/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012518 extends EgfSequence {

  /** Construct the sequence. */
  public A012518() {
    super(0, "sech((sinh(x)*log(1+x)))");
  }
}
