package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012401 Expansion of e.g.f.: sinh(arctan(x)*log(x+1))=2/2!*x^2-3/3!*x^3-10/5!*x^5+328/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012401 extends EgfSequence {

  /** Construct the sequence. */
  public A012401() {
    super(0, "sinh((atan(x)*log(1+x)))");
  }
}
