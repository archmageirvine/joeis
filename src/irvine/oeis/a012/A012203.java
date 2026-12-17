package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012203 E.g.f.: exp(arctan(arctan(x))) = 1+x+1/2!*x^2-3/3!*x^3-15/4!*x^4+49/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012203 extends EgfSequence {

  /** Construct the sequence. */
  public A012203() {
    super(0, "exp(atan(atan(x)))");
  }
}
