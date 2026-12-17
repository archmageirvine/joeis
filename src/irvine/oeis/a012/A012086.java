package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012086 sech(arcsin(tan(x)))=1-1/2!*x^2-7/4!*x^4-121/6!*x^6-5167/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012086 extends EgfSequence {

  /** Construct the sequence. */
  public A012086() {
    super(0, 2, "sech(asin(tan(x)))");
  }
}
