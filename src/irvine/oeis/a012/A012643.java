package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012643 cosh(arcsinh(x)*cos(x))=1+1/2!*x^2-15/4!*x^4+225/6!*x^6-3423/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012643 extends EgfSequence {

  /** Construct the sequence. */
  public A012643() {
    super(0, 2, "cosh((asinh(x)*cos(x)))");
  }
}
