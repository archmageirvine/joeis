package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012583 Expansion of e.g.f.: sech(arcsinh(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-210/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012583 extends EgfSequence {

  /** Construct the sequence. */
  public A012583() {
    super(0, "sech((asinh(x)*log(1+x)))");
  }
}
