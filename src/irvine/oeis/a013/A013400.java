package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013400 tan(arcsin(x)-tan(x))=-1/3!*x^3-7/5!*x^5-47/7!*x^7+2529/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013400 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013400() {
    super(0, 3, 2, "tan((asin(x)-tan(x)))");
  }
}
