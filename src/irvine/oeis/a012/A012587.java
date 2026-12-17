package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012587 E.g.f.: tan(arcsinh(x)*exp(x))=x+2/2!*x^2+4/3!*x^3+24/4!*x^4+180/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012587 extends EgfSequence {

  /** Construct the sequence. */
  public A012587() {
    super(0, "tan((asinh(x)*exp(x)))");
  }
}
