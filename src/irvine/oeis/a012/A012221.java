package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012221 sech(arctan(arcsinh(x)))=1-1/2!*x^2+17/4!*x^4-769/6!*x^6+66401/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012221 extends EgfSequence {

  /** Construct the sequence. */
  public A012221() {
    super(0, 2, "sech(atan(asinh(x)))");
  }
}
