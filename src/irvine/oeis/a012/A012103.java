package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012103 cos(arcsin(sinh(x))) = 1-1/2!*x^2-7/4!*x^4-121/6!*x^6-5167/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012103 extends EgfSequence {

  /** Construct the sequence. */
  public A012103() {
    super(0, 2, "cos(asin(sinh(x)))");
  }
}
