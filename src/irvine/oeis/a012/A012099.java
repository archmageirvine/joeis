package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012099 Expansion of e.g.f.: exp(arcsin(sinh(x)))=1+x+1/2!*x^2+3/3!*x^3+9/4!*x^4+41/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012099 extends EgfSequence {

  /** Construct the sequence. */
  public A012099() {
    super(0, "exp(asin(sinh(x)))");
  }
}
