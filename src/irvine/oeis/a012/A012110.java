package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012110 sech(arcsin(sinh(x)))=1-1/2!*x^2-3/4!*x^4-21/6!*x^6-1543/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012110 extends EgfSequence {

  /** Construct the sequence. */
  public A012110() {
    super(0, 2, "sech(asin(sinh(x)))");
  }
}
