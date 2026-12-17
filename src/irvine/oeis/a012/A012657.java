package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012657 E.g.f.: sec(tanh(x)*log(x+1))=1+12/4!*x^4-60/5!*x^5+90/6!*x^6-420/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012657 extends EgfSequence {

  /** Construct the sequence. */
  public A012657() {
    super(0, "sec((tanh(x)*log(1+x)))");
  }
}
