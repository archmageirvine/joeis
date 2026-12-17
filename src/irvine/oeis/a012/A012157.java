package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012157 sec(tan(sinh(x)))=1+1/2!*x^2+17/4!*x^4+673/6!*x^6+48929/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012157 extends EgfSequence {

  /** Construct the sequence. */
  public A012157() {
    super(0, 2, "sec(tan(sinh(x)))");
  }
}
