package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012707 Expansion of e.g.f.: sec(arctanh(x)*log(x+1))=1+12/4!*x^4-60/5!*x^5+570/6!*x^6-3780/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012707 extends EgfSequence {

  /** Construct the sequence. */
  public A012707() {
    super(0, "sec((atanh(x)*log(1+x)))");
  }
}
