package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013257 Expansion of e.g.f.: sech(log(x+1)-arctan(x))=1-3/4!*x^4+40/5!*x^5-250/6!*x^6+840/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013257 extends EgfSequence {

  /** Construct the sequence. */
  public A013257() {
    super(0, "sech((log(1+x)-atan(x)))");
  }
}
