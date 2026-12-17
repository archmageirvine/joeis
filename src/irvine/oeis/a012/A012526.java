package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012526 tan(sinh(x)*sin(x))=2/2!*x^2+232/6!*x^6+443552/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012526 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012526() {
    super(0, 2, 4, "tan((sinh(x)*sin(x)))");
  }
}
