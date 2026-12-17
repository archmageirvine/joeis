package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012202 sech(arctan(arcsin(x)))=1-1/2!*x^2+9/4!*x^4-249/6!*x^6+11953/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012202 extends EgfSequence {

  /** Construct the sequence. */
  public A012202() {
    super(0, 2, "sech(atan(asin(x)))");
  }
}
