package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012405 Expansion of e.g.f.: cosh(arctan(x)*log(x+1))=1+12/4!*x^4-60/5!*x^5+90/6!*x^6-420/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012405 extends EgfSequence {

  /** Construct the sequence. */
  public A012405() {
    super(0, "cosh((atan(x)*log(1+x)))");
  }
}
