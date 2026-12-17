package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012352 Expansion of e.g.f.: sin(tan(x)*log(x+1))=2/2!*x^2-3/3!*x^3+16/4!*x^4-50/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012352 extends EgfSequence {

  /** Construct the sequence. */
  public A012352() {
    super(0, "sin((tan(x)*log(1+x)))");
  }
}
