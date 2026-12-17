package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012963 Expansion of e.g.f.: arctan(arctan(x)+log(x+1))=2*x-1/2!*x^2-16/3!*x^3+42/4!*x^4+756/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012963 extends EgfSequence {

  /** Construct the sequence. */
  public A012963() {
    super(0, "atan((atan(x)+log(1+x)))");
  }
}
