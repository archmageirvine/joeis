package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012351 sech(arcsin(x)*arcsin(x))=1-12/4!*x^4-240/6!*x^6-1008/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012351 extends EgfSequence {

  /** Construct the sequence. */
  public A012351() {
    super(0, 2, "sech((asin(x)^2))");
  }
}
