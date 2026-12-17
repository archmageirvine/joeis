package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012634 E.g.f.: exp(arcsinh(x)*cos(x))=1+x+1/2!*x^2-3/3!*x^3-15/4!*x^4-15/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012634 extends EgfSequence {

  /** Construct the sequence. */
  public A012634() {
    super(0, "exp((asinh(x)*cos(x)))");
  }
}
