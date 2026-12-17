package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013347 -sinh(sin(x)-arcsin(x))=2/3!*x^3+8/5!*x^5+226/7!*x^7+13264/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013347 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013347() {
    super(0, 3, 2, "sinh((asin(x)-sin(x)))");
  }
}
