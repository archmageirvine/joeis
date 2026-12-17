package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012523 sech(sinh(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-23/4!*x^4-20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012523 extends EgfSequence {

  /** Construct the sequence. */
  public A012523() {
    super(0, "sech((sinh(x)*exp(x)))");
  }
}
