package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012087 Expansion of e.g.f.: exp(arcsin(arctan(x)))=1+x+1/2!*x^2-3/4!*x^4+4/5!*x^5+69/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012087 extends EgfSequence {

  /** Construct the sequence. */
  public A012087() {
    super(0, "exp(asin(atan(x)))");
  }
}
