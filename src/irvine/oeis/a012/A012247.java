package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012247 exp(sinh(arctan(x)))=1+x+1/2!*x^2-3/4!*x^4-4/5!*x^5+21/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012247 extends EgfSequence {

  /** Construct the sequence. */
  public A012247() {
    super(0, "exp(sinh(atan(x)))");
  }
}
