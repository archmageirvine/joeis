package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012723 exp(arctanh(x)*arcsin(x))=1+2/2!*x^2+24/4!*x^4+718/6!*x^6+40040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012723 extends EgfSequence {

  /** Construct the sequence. */
  public A012723() {
    super(0, 2, "exp((atanh(x)*asin(x)))");
  }
}
