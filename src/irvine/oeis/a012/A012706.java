package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012706 Expansion of e.g.f.: cosh(arctanh(x)*log(x+1)) = 1+12/4!*x^4-60/5!*x^5+570/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012706 extends EgfSequence {

  /** Construct the sequence. */
  public A012706() {
    super(0, "cosh((atanh(x)*log(1+x)))");
  }
}
