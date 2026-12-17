package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013345 -arctan(sin(x)-arcsin(x))=2/3!*x^3+8/5!*x^5+226/7!*x^7+6544/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013345 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013345() {
    super(0, 3, 2, "atan((asin(x)-sin(x)))");
  }
}
