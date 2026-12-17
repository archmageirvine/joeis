package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012453 cosh(arctan(x)*tan(x))=1+12/4!*x^4+10640/8!*x^8-241920/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012453 extends EgfSequence {

  /** Construct the sequence. */
  public A012453() {
    super(0, 2, "cosh((atan(x)*tan(x)))");
  }
}
