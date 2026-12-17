package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013354 arctan(sin(x)-tan(x))=-3/3!*x^3-15/5!*x^5-273/7!*x^7+7185/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013354 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013354() {
    super(0, 3, 2, "atan((sin(x)-tan(x)))");
  }
}
