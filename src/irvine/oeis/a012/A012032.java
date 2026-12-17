package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012032 sec(sin(sinh(x)))=1+1/2!*x^2+5/4!*x^4+13/6!*x^6-1303/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012032 extends EgfSequence {

  /** Construct the sequence. */
  public A012032() {
    super(0, 2, "sec(sin(sinh(x)))");
  }
}
