package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012708 Expansion of e.g.f.: sech(arctanh(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-570/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012708 extends EgfSequence {

  /** Construct the sequence. */
  public A012708() {
    super(0, "sech((atanh(x)*log(1+x)))");
  }
}
