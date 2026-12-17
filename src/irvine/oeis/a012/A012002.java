package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012002 arctan(log(cos(x)))=-1/2!*x^2-2/4!*x^4+14/6!*x^6+568/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012002 extends EgfSequence {

  /** Construct the sequence. */
  public A012002() {
    super(0, 2, "atan(log(cos(x)))");
  }
}
