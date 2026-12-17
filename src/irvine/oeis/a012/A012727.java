package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012727 exp(arctanh(x)*arctan(x))=1+2/2!*x^2+12/4!*x^4+328/6!*x^6+13328/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012727 extends EgfSequence {

  /** Construct the sequence. */
  public A012727() {
    super(0, 2, "exp((atanh(x)*atan(x)))");
  }
}
