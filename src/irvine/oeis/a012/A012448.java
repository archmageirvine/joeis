package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012448 cos(arctan(x)*tan(x))=1-12/4!*x^4-7280/8!*x^8+241920/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012448 extends EgfSequence {

  /** Construct the sequence. */
  public A012448() {
    super(0, 2, "cos((atan(x)*tan(x)))");
  }
}
