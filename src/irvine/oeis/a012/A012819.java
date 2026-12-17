package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012819 E.g.f.: sec(sec(x)*sinh(x))=1+1/2!*x^2+21/4!*x^4+837/6!*x^6+60585/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012819 extends EgfSequence {

  /** Construct the sequence. */
  public A012819() {
    super(0, 2, "sec((sec(x)*sinh(x)))");
  }
}
