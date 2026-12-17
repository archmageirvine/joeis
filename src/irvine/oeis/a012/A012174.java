package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012174 Expansion of e.g.f.: exp(tan(arctanh(x)))=1+x+1/2!*x^2+5/3!*x^3+17/4!*x^4+121/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012174 extends EgfSequence {

  /** Construct the sequence. */
  public A012174() {
    super(0, "exp(tan(atanh(x)))");
  }
}
