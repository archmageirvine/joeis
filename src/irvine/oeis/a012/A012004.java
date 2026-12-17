package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012004 arcsinh(log(cos(x)))=-1/2!*x^2-2/4!*x^4-1/6!*x^6+148/8!*x^8-61/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012004 extends EgfSequence {

  /** Construct the sequence. */
  public A012004() {
    super(0, 2, "asinh(log(cos(x)))");
  }
}
