package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012603 cos(arcsinh(x)*arcsin(x))=1-12/4!*x^4-3248/8!*x^8-19157952/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012603 extends EgfSequence {

  /** Construct the sequence. */
  public A012603() {
    super(0, 4, "cos((asinh(x)*asin(x)))");
  }
}
