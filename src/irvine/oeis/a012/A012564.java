package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012564 sec(sinh(x)*arctan(x))=1+12/4!*x^4-120/6!*x^6+15120/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012564 extends EgfSequence {

  /** Construct the sequence. */
  public A012564() {
    super(0, 2, "sec((sinh(x)*atan(x)))");
  }
}
