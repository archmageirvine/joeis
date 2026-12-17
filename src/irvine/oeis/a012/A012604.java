package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012604 arcsinh(arcsinh(x)*arcsin(x))=2/2!*x^2-32/6!*x^6+237312/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012604 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012604() {
    super(0, 2, 4, "asinh((asinh(x)*asin(x)))");
  }
}
