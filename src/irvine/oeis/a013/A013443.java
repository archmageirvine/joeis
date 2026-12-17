package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013443 tan(tan(x)-arctan(x))=4/3!*x^3-8/5!*x^5+992/7!*x^7+3456/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013443 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013443() {
    super(0, 3, 2, "tan((tan(x)-atan(x)))");
  }
}
