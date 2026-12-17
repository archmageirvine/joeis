package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012831 cosh(sec(x)*arcsinh(x))=1+1/2!*x^2+9/4!*x^4+225/6!*x^6+6993/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012831 extends EgfSequence {

  /** Construct the sequence. */
  public A012831() {
    super(0, 2, "cosh((sec(x)*asinh(x)))");
  }
}
