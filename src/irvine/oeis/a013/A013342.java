package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013342 Expansion of e.g.f.: exp(sin(x)-arcsin(x))=1-2/3!*x^3-8/5!*x^5+40/6!*x^6-226/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013342 extends EgfSequence {

  /** Construct the sequence. */
  public A013342() {
    super(0, "exp((sin(x)-asin(x)))");
  }
}
