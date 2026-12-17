package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013358 sec(sin(x)-tan(x))=1+90/6!*x^6+2520/8!*x^8+126630/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013358 extends EgfSequence {

  /** Construct the sequence. */
  public A013358() {
    super(0, 2, "sec((sin(x)-tan(x)))");
  }
}
