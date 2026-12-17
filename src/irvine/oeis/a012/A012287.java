package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012287 Expansion of e.g.f. arctanh(sin(x)*log(x+1))=2/2!*x^2-3/3!*x^3+4/4!*x^4-20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012287 extends EgfSequence {

  /** Construct the sequence. */
  public A012287() {
    super(0, "atanh((sin(x)*log(1+x)))");
  }
}
