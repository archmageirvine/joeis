package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012364 E.g.f.: sec(tan(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+37/4!*x^4+260/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012364 extends EgfSequence {

  /** Construct the sequence. */
  public A012364() {
    super(0, "sec((tan(x)*exp(x)))");
  }
}
