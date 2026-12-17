package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013399 arcsin(arcsin(x)-tan(x))=-1/3!*x^3-7/5!*x^5-47/7!*x^7+2809/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013399 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013399() {
    super(0, 3, 2, "asin((asin(x)-tan(x)))");
  }
}
