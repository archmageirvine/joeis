package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012597 arcsinh(arcsinh(x)*sin(x))=2/2!*x^2-8/4!*x^4-40/6!*x^6+4352/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012597 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012597() {
    super(0, 2, 2, "asinh((asinh(x)*sin(x)))");
  }
}
