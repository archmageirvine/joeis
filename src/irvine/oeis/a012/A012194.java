package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012194 exp(arctan(arcsin(x)))=1+x+1/2!*x^2-3/4!*x^4+4/5!*x^5+69/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012194 extends EgfSequence {

  /** Construct the sequence. */
  public A012194() {
    super(0, "exp(atan(asin(x)))");
  }
}
