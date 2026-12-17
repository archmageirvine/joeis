package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012735 cosh(arctanh(x)*arctan(x)) = 1+12/4!*x^4+13328/8!*x^8+123701952/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012735 extends EgfSequence {

  /** Construct the sequence. */
  public A012735() {
    super(0, 4, "cosh((atanh(x)*atan(x)))");
  }
}
