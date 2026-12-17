package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013343 -sin(sin(x)-arcsin(x))=2/3!*x^3+8/5!*x^5+226/7!*x^7+8784/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013343 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013343() {
    super(0, 3, 2, "sin((asin(x)-sin(x)))");
  }
}
