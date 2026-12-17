package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013409 tan(arcsin(x)-arctan(x))=3/3!*x^3-15/5!*x^5+945/7!*x^7-14175/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013409 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013409() {
    super(0, 3, 2, "tan((asin(x)-atan(x)))");
  }
}
