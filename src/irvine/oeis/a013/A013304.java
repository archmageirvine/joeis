package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013304 sech(log(x+1)-arctanh(x))=1-3/4!*x^4-90/6!*x^6-4095/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013304 extends EgfSequence {

  /** Construct the sequence. */
  public A013304() {
    super(0, 2, "sech((log(1+x)-atanh(x)))");
  }
}
