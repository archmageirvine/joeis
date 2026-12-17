package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013256 Expansion of e.g.f.: sec(log(x+1)-arctan(x))=1+3/4!*x^4-40/5!*x^5+250/6!*x^6-840/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013256 extends EgfSequence {

  /** Construct the sequence. */
  public A013256() {
    super(0, "sec((log(1+x)-atan(x)))");
  }
}
