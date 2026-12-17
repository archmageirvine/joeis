package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012210 cosh(arctan(arctan(x)))=1+1/2!*x^2-15/4!*x^4+609/6!*x^6-48031/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012210 extends EgfSequence {

  /** Construct the sequence. */
  public A012210() {
    super(0, 2, "cosh(atan(atan(x)))");
  }
}
