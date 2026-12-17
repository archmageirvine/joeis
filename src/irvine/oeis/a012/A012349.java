package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012349 cosh(arcsin(x)*arcsin(x))=1+12/4!*x^4+240/6!*x^6+11088/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012349 extends EgfSequence {

  /** Construct the sequence. */
  public A012349() {
    super(0, 2, "cosh((asin(x)^2))");
  }
}
