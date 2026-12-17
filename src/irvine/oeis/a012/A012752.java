package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012752 exp(arctanh(x)*arcsinh(x)) = 1+2/2!*x^2+16/4!*x^4+398/6!*x^6+18072/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012752 extends EgfSequence {

  /** Construct the sequence. */
  public A012752() {
    super(0, 2, "exp((atanh(x)*asinh(x)))");
  }
}
