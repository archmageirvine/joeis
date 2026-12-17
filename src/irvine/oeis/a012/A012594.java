package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012594 Expansion of e.g.f.: sec(arcsinh(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+25/4!*x^4+140/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012594 extends EgfSequence {

  /** Construct the sequence. */
  public A012594() {
    super(0, "sec((asinh(x)*exp(x)))");
  }
}
