package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013365 sinh(sin(x)-arctan(x))=1/3!*x^3-23/5!*x^5+719/7!*x^7-40039/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013365 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013365() {
    super(0, 3, 2, "sinh((sin(x)-atan(x)))");
  }
}
