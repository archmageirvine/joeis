package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012246 E.g.f.: exp(sinh(arcsin(x)))=1+x+1/2!*x^2+3/3!*x^3+9/4!*x^4+41/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012246 extends EgfSequence {

  /** Construct the sequence. */
  public A012246() {
    super(0, "exp(sinh(asin(x)))");
  }
}
