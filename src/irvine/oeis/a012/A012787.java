package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012787 cos(sec(x)*arcsin(x))=1-1/2!*x^2-15/4!*x^4-345/6!*x^6-11263/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012787 extends EgfSequence {

  /** Construct the sequence. */
  public A012787() {
    super(0, 2, "cos((sec(x)*asin(x)))");
  }
}
