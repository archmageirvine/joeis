package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012394 sec(tan(x)*tan(x))=1+12/4!*x^4+480/6!*x^6+32592/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012394 extends EgfSequence {

  /** Construct the sequence. */
  public A012394() {
    super(0, 2, "sec((tan(x)^2))");
  }
}
