package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012201 cosh(arctan(arcsin(x)))=1+1/2!*x^2-3/4!*x^4+69/6!*x^6-1159/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012201 extends EgfSequence {

  /** Construct the sequence. */
  public A012201() {
    super(0, 2, "cosh(atan(asin(x)))");
  }
}
