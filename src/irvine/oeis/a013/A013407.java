package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013407 E.g.f.: exp(arcsin(x)-arctan(x))=1+3/3!*x^3-15/5!*x^5+90/6!*x^6+945/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013407 extends EgfSequence {

  /** Construct the sequence. */
  public A013407() {
    super(0, "exp((asin(x)-atan(x)))");
  }
}
