package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012713 E.g.f.: arctan(arctanh(x)*exp(x))=x+2/2!*x^2+3/3!*x^3-12/4!*x^4-147/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012713 extends EgfSequence {

  /** Construct the sequence. */
  public A012713() {
    super(0, "atan((atanh(x)*exp(x)))");
  }
}
