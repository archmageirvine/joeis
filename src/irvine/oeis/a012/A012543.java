package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012543 sec(sinh(x)*arcsin(x))=1+12/4!*x^4+240/6!*x^6+15120/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012543 extends EgfSequence {

  /** Construct the sequence. */
  public A012543() {
    super(0, 2, "sec((sinh(x)*asin(x)))");
  }
}
