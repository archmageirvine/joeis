package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012350 sec(arcsin(x)*arcsin(x))=1+12/4!*x^4+240/6!*x^6+17808/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012350 extends EgfSequence {

  /** Construct the sequence. */
  public A012350() {
    super(0, 2, "sec((asin(x)^2))");
  }
}
