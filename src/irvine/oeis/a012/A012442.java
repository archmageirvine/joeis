package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012442 sec(arctan(x)*arcsin(x))=1+12/4!*x^4-120/6!*x^6+17808/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012442 extends EgfSequence {

  /** Construct the sequence. */
  public A012442() {
    super(0, 2, "sec((atan(x)*asin(x)))");
  }
}
