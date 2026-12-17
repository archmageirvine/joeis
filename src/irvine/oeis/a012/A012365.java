package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012365 Expansion of e.g.f.: sech(tan(x)*exp(x))=1-1/2!*x^2-6/3!*x^3-27/4!*x^4-60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012365 extends EgfSequence {

  /** Construct the sequence. */
  public A012365() {
    super(0, "sech((tan(x)*exp(x)))");
  }
}
