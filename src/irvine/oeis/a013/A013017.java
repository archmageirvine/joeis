package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013017 Expansion of e.g.f.: arctan(sinh(x)+log(x+1))=2*x-1/2!*x^2-13/3!*x^3+42/4!*x^4+493/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013017 extends EgfSequence {

  /** Construct the sequence. */
  public A013017() {
    super(0, "atan((sinh(x)+log(1+x)))");
  }
}
