package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012193 sech(arctan(sin(x)))=1-1/2!*x^2+17/4!*x^4-721/6!*x^6+58337/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012193 extends EgfSequence {

  /** Construct the sequence. */
  public A012193() {
    super(0, 2, "sech(atan(sin(x)))");
  }
}
