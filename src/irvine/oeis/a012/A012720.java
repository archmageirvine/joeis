package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012720 sech(arctanh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-27/4!*x^4-60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012720 extends EgfSequence {

  /** Construct the sequence. */
  public A012720() {
    super(0, "sech((atanh(x)*exp(x)))");
  }
}
