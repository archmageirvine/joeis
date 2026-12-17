package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013032 Expansion of e.g.f.: exp(sinh(x)+arcsin(x))=1+2*x+4/2!*x^2+10/3!*x^3+32/4!*x^4+122/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013032 extends EgfSequence {

  /** Construct the sequence. */
  public A013032() {
    super(0, "exp((sinh(x)+asin(x)))");
  }
}
