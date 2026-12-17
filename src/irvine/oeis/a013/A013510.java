package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013510 arcsinh(sec(x)-sech(x))=2/2!*x^2+2/6!*x^6+65762/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013510 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013510() {
    super(0, 2, 4, "asinh((sec(x)-sech(x)))");
  }
}
