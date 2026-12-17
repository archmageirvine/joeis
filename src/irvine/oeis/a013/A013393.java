package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013393 sinh(sin(x)-arctanh(x))=-3/3!*x^3-23/5!*x^5-721/7!*x^7-47879/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013393 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013393() {
    super(0, 3, 2, "sinh((atanh(x)-sin(x)))");
  }
}
