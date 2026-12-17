package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013015 Expansion of e.g.f.: arcsin(sinh(x)+log(x+1))=2*x-1/2!*x^2+11/3!*x^3-30/4!*x^4+463/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013015 extends EgfSequence {

  /** Construct the sequence. */
  public A013015() {
    super(0, "asin((sinh(x)+log(1+x)))");
  }
}
