package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012138 cos(arcsin(arctanh(x)))=1-1/2!*x^2-11/4!*x^4-349/6!*x^6-22455/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012138 extends EgfSequence {

  /** Construct the sequence. */
  public A012138() {
    super(0, 2, "cos(asin(atanh(x)))");
  }
}
