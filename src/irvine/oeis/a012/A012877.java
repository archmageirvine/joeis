package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012877 Expansion of e.g.f.: sech(sech(x)*log(x+1))=1-1/2!*x^2+3/3!*x^3+6/4!*x^4-60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012877 extends EgfSequence {

  /** Construct the sequence. */
  public A012877() {
    super(0, "sech((sech(x)*log(1+x)))");
  }
}
