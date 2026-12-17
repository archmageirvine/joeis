package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012465 cosh(arctan(x)*arctan(x))=1+12/4!*x^4-480/6!*x^6+31248/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012465 extends EgfSequence {

  /** Construct the sequence. */
  public A012465() {
    super(0, 2, "cosh((atan(x)^2))");
  }
}
