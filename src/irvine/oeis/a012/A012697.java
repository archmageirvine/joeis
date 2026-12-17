package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012697 Expansion of e.g.f.: exp(arctanh(x)*log(x+1))=1+2/2!*x^2-3/3!*x^3+28/4!*x^4-110/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012697 extends EgfSequence {

  /** Construct the sequence. */
  public A012697() {
    super(0, "exp((atanh(x)*log(1+x)))");
  }
}
