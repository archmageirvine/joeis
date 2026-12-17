package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012360 Expansion of e.g.f.: sech(tan(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-570/6!*x^6+3780/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012360 extends EgfSequence {

  /** Construct the sequence. */
  public A012360() {
    super(0, "sech((tan(x)*log(1+x)))");
  }
}
