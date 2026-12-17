package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012418 Expansion of e.g.f.: sec(arctan(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+21/4!*x^4+100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012418 extends EgfSequence {

  /** Construct the sequence. */
  public A012418() {
    super(0, "sec((atan(x)*exp(x)))");
  }
}
