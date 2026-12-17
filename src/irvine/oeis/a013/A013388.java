package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013388 Expansion of e.g.f.: exp(sin(x)-arctanh(x))=1-3/3!*x^3-23/5!*x^5+90/6!*x^6-721/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013388 extends EgfSequence {

  /** Construct the sequence. */
  public A013388() {
    super(0, "exp((sin(x)-atanh(x)))");
  }
}
