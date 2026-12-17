package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012231 exp(arctan(arctanh(x)))=1+x+1/2!*x^2+1/3!*x^3+1/4!*x^4+9/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012231 extends EgfSequence {

  /** Construct the sequence. */
  public A012231() {
    super(0, "exp(atan(atanh(x)))");
  }
}
