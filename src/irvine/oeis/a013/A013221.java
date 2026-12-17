package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013221 Expansion of e.g.f.: sech(log(x+1)-sin(x))=1-3/4!*x^4+30/5!*x^5-180/6!*x^6+1113/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013221 extends EgfSequence {

  /** Construct the sequence. */
  public A013221() {
    super(0, "sech((log(1+x)-sin(x)))");
  }
}
