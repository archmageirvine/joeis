package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012220 cosh(arctan(arcsinh(x)))=1+1/2!*x^2-11/4!*x^4+349/6!*x^6-22007/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012220 extends EgfSequence {

  /** Construct the sequence. */
  public A012220() {
    super(0, 2, "cosh(atan(asinh(x)))");
  }
}
