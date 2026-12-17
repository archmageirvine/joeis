package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012732 cos(arctanh(x)*arctan(x)) = 1-12/4!*x^4-9968/8!*x^8-77575872/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012732 extends EgfSequence {

  /** Construct the sequence. */
  public A012732() {
    super(0, 4, "cos((atanh(x)*atan(x)))");
  }
}
