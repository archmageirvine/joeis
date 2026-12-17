package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013482 exp(cos(x)-sech(x))=1-4/4!*x^4+60/6!*x^6-824/8!*x^8+120/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013482 extends EgfSequence {

  /** Construct the sequence. */
  public A013482() {
    super(0, 2, "exp((cos(x)-sech(x)))");
  }
}
