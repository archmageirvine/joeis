package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012333 sinh(arcsin(x)*sin(x))=2/2!*x^2+160/6!*x^6+1344/8!*x^8+216448/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012333 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012333() {
    super(0, 2, 2, "sinh((asin(x)*sin(x)))");
  }
}
