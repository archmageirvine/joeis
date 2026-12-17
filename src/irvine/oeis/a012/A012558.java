package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012558 arctan(sinh(x)*arctan(x))=2/2!*x^2-4/4!*x^4-130/6!*x^6+2200/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012558 extends EgfSequence {

  /** Construct the sequence. */
  public A012558() {
    super(0, 2, "atan((sinh(x)*atan(x)))");
  }
}
