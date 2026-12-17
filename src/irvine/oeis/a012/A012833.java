package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012833 sech(sec(x)*arcsinh(x))=1-1/2!*x^2-3/4!*x^4-45/6!*x^6+2457/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012833 extends EgfSequence {

  /** Construct the sequence. */
  public A012833() {
    super(0, 2, "sech((sec(x)*asinh(x)))");
  }
}
