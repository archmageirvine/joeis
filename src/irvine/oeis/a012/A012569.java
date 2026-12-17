package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012569 sec(sinh(x)*cos(x))=1+1/2!*x^2-3/4!*x^4-123/6!*x^6-455/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012569 extends EgfSequence {

  /** Construct the sequence. */
  public A012569() {
    super(0, 2, "sec((sinh(x)*cos(x)))");
  }
}
