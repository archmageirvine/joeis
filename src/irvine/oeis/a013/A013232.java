package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013232 Expansion of e.g.f.: sec(log(x+1)-arcsin(x))=1+3/4!*x^4-10/5!*x^5+100/6!*x^6-525/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013232 extends EgfSequence {

  /** Construct the sequence. */
  public A013232() {
    super(0, "sec((log(1+x)-asin(x)))");
  }
}
