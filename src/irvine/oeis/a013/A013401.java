package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013401 arctan(arcsin(x)-tan(x)) = -1/3!*x^3 - 7/5!*x^5 - 47/7!*x^7 + 3649/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013401 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013401() {
    super(4, 3, 2, "atan((asin(x)-tan(x)))");
  }
}
