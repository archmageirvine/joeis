package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012605 tanh(arcsinh(x)*arcsin(x))=2/2!*x^2-152/6!*x^6+227232/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012605 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012605() {
    super(0, 2, 4, "tanh((asinh(x)*asin(x)))");
  }
}
