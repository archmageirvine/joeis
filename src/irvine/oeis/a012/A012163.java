package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012163 cos(tan(arcsinh(x)))=1-1/2!*x^2-3/4!*x^4-21/6!*x^6+185/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012163 extends EgfSequence {

  /** Construct the sequence. */
  public A012163() {
    super(0, 2, "cos(tan(asinh(x)))");
  }
}
