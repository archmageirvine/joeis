package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012446 arcsin(arctan(x)*tan(x))=2/2!*x^2+280/6!*x^6-2688/8!*x^8+1016608/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012446 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012446() {
    super(0, 2, 2, "asin((atan(x)*tan(x)))");
  }
}
