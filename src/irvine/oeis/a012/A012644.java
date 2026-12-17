package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012644 sec(arcsinh(x)*cos(x))=1+1/2!*x^2-11/4!*x^4-35/6!*x^6+7817/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012644 extends EgfSequence {

  /** Construct the sequence. */
  public A012644() {
    super(0, 2, "sec((asinh(x)*cos(x)))");
  }
}
