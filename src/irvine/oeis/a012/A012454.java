package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012454 sec(arctan(x)*tan(x))=1+12/4!*x^4+17360/8!*x^8-241920/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012454 extends EgfSequence {

  /** Construct the sequence. */
  public A012454() {
    super(0, 2, "sec((atan(x)*tan(x)))");
  }
}
