package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013417 arcsin(arcsin(x)-arcsinh(x))=2/3!*x^3+450/7!*x^7+2240/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013417 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013417() {
    super(0, 3, 2, "asin((asin(x)-asinh(x)))");
  }
}
