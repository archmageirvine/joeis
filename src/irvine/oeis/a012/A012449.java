package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012449 sinh(arctan(x)*tan(x))=2/2!*x^2+280/6!*x^6-2688/8!*x^8+774688/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012449 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012449() {
    super(0, 2, 2, "sinh((atan(x)*tan(x)))");
  }
}
