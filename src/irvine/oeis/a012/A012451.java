package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012451 tanh(arctan(x)*tan(x))=2/2!*x^2-80/6!*x^6-2688/8!*x^8+18688/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012451 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012451() {
    super(0, 2, 2, "tanh((atan(x)*tan(x)))");
  }
}
