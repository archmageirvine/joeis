package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013441 sin(tan(x)-arctan(x))=4/3!*x^3-8/5!*x^5+992/7!*x^7-50304/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013441 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013441() {
    super(0, 3, 2, "sin((tan(x)-atan(x)))");
  }
}
