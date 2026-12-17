package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013507 arctan(sec(x)-sech(x))=2/2!*x^2-118/6!*x^6+211922/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013507 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013507() {
    super(0, 2, 4, "atan((sec(x)-sech(x)))");
  }
}
