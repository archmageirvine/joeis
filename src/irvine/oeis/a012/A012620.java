package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012620 sec(arcsinh(x)*tan(x))=1+12/4!*x^4+120/6!*x^6+15120/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012620 extends EgfSequence {

  /** Construct the sequence. */
  public A012620() {
    super(0, 2, "sec((asinh(x)*tan(x)))");
  }
}
