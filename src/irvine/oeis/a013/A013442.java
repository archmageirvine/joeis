package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013442 arcsin(tan(x)-arctan(x))=4/3!*x^3-8/5!*x^5+992/7!*x^7-14464/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013442 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013442() {
    super(0, 3, 2, "asin((tan(x)-atan(x)))");
  }
}
