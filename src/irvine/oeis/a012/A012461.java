package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012461 sinh(arctan(x)*arctan(x))=2/2!*x^2-16/4!*x^4+488/6!*x^6-30336/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012461 extends EgfSequence {

  /** Construct the sequence. */
  public A012461() {
    super(0, 2, "sinh((atan(x)^2))");
  }
}
