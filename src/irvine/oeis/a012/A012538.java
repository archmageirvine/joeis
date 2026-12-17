package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012538 cos(sinh(x)*arcsin(x))=1-12/4!*x^4-240/6!*x^6-5040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012538 extends EgfSequence {

  /** Construct the sequence. */
  public A012538() {
    super(0, 2, "cos((sinh(x)*asin(x)))");
  }
}
