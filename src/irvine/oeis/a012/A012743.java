package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012743 cos(arctanh(x)*cos(x))=1-1/2!*x^2+5/4!*x^4-85/6!*x^6-887/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012743 extends EgfSequence {

  /** Construct the sequence. */
  public A012743() {
    super(0, 2, "cos((atanh(x)*cos(x)))");
  }
}
