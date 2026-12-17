package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012507 sec(cos(x)*arctan(x))=1+1/2!*x^2-15/4!*x^4+105/6!*x^6+8897/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012507 extends EgfSequence {

  /** Construct the sequence. */
  public A012507() {
    super(0, 2, "sec((cos(x)*atan(x)))");
  }
}
