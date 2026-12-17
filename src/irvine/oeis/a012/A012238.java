package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012238 cosh(arctan(arctanh(x)))=1+1/2!*x^2+1/4!*x^4+49/6!*x^6+1345/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012238 extends EgfSequence {

  /** Construct the sequence. */
  public A012238() {
    super(0, 2, "cosh(atan(atanh(x)))");
  }
}
