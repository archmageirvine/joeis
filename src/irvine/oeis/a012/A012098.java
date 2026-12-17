package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012098 sech(arcsin(arctan(x)))=1-1/2!*x^2+9/4!*x^4-249/6!*x^6+13297/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012098 extends EgfSequence {

  /** Construct the sequence. */
  public A012098() {
    super(0, 2, "sech(asin(atan(x)))");
  }
}
