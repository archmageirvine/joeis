package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013408 arcsin(arcsin(x)-arctan(x))=3/3!*x^3-15/5!*x^5+945/7!*x^7-21735/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013408 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013408() {
    super(0, 3, 2, "asin((asin(x)-atan(x)))");
  }
}
