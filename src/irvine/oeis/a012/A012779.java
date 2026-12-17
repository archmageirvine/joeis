package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012779 Expansion of e.g.f.: sech(sec(x)*log(x+1))=1-1/2!*x^2+3/3!*x^3-18/4!*x^4+60/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012779 extends EgfSequence {

  /** Construct the sequence. */
  public A012779() {
    super(0, "sech((sec(x)*log(1+x)))");
  }
}
