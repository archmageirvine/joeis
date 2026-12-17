package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012292 Expansion of e.g.f. arctanh(sin(x)*exp(x)) = x+2/2!*x^2+4/3!*x^3+24/4!*x^4+180/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012292 extends EgfSequence {

  /** Construct the sequence. */
  public A012292() {
    super(0, "atanh((sin(x)*exp(x)))");
  }
}
