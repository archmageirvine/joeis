package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013281 Expansion of e.g.f.: sech(log(x+1)-arcsinh(x))=1-3/4!*x^4+30/5!*x^5-180/6!*x^6+945/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013281 extends EgfSequence {

  /** Construct the sequence. */
  public A013281() {
    super(0, "sech((log(1+x)-asinh(x)))");
  }
}
