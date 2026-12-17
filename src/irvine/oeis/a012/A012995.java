package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012995 sec(arctan(x)+arcsin(x))=1+4/2!*x^2+72/4!*x^4+3510/6!*x^6+315000/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012995 extends EgfSequence {

  /** Construct the sequence. */
  public A012995() {
    super(0, 2, "sec((atan(x)+asin(x)))");
  }
}
