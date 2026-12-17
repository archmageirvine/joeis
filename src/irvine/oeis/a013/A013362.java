package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013362 tan(sin(x)-arctan(x))=1/3!*x^3-23/5!*x^5+719/7!*x^7-39759/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013362 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013362() {
    super(0, 3, 2, "tan((sin(x)-atan(x)))");
  }
}
