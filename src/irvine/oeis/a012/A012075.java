package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012075 Expansion of e.g.f.: exp(arcsin(tan(x)))=1+x+1/2!*x^2+4/3!*x^3+13/4!*x^4+76/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012075 extends EgfSequence {

  /** Construct the sequence. */
  public A012075() {
    super(0, "exp(asin(tan(x)))");
  }
}
