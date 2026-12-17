package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012737 sech(arctanh(x)*arctan(x))=1-12/4!*x^4-3248/8!*x^8-25240512/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012737 extends EgfSequence {

  /** Construct the sequence. */
  public A012737() {
    super(0, 4, "sech((atanh(x)*atan(x)))");
  }
}
