package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012185 Expansion of e.g.f.: exp(arctan(sin(x)))=1+x+1/2!*x^2-2/3!*x^3-11/4!*x^4+16/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012185 extends EgfSequence {

  /** Construct the sequence. */
  public A012185() {
    super(0, "exp(atan(sin(x)))");
  }
}
