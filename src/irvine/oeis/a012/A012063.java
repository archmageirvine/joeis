package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012063 exp(arcsin(arcsin(x)))=1+x+1/2!*x^2+3/3!*x^3+9/4!*x^4+49/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012063 extends EgfSequence {

  /** Construct the sequence. */
  public A012063() {
    super(0, "exp(asin(asin(x)))");
  }
}
