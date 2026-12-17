package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012615 cos(arcsinh(x)*tan(x))=1-12/4!*x^4-120/6!*x^6-5040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012615 extends EgfSequence {

  /** Construct the sequence. */
  public A012615() {
    super(0, 2, "cos((asinh(x)*tan(x)))");
  }
}
