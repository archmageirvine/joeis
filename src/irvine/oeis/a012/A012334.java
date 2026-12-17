package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012334 arcsinh(arcsin(x)*sin(x))=2/2!*x^2-80/6!*x^6+1344/8!*x^8+256768/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012334 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012334() {
    super(0, 2, 2, "asinh((asin(x)*sin(x)))");
  }
}
