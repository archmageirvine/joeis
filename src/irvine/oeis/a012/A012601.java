package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012601 tan(arcsinh(x)*arcsin(x))=2/2!*x^2+328/6!*x^6+1114272/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012601 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012601() {
    super(0, 2, 4, "tan((asinh(x)*asin(x)))");
  }
}
