package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012508 sech(cos(x)*arctan(x))=1-1/2!*x^2+25/4!*x^4-1105/6!*x^6+91313/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012508 extends EgfSequence {

  /** Construct the sequence. */
  public A012508() {
    super(0, 2, "sech((cos(x)*atan(x)))");
  }
}
