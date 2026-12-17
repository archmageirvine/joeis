package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012074 sech(arcsin(arcsin(x)))=1-1/2!*x^2-3/4!*x^4-69/6!*x^6-3335/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012074 extends EgfSequence {

  /** Construct the sequence. */
  public A012074() {
    super(0, 2, "sech(asin(asin(x)))");
  }
}
