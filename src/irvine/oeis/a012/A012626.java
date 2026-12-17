package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012626 arctan(arcsinh(x)*arctan(x))=2/2!*x^2-12/4!*x^4-2/6!*x^6+10248/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012626 extends EgfSequence {

  /** Construct the sequence. */
  public A012626() {
    super(0, 2, "atan((asinh(x)*atan(x)))");
  }
}
