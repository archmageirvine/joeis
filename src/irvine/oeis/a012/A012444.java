package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012444 exp(arctan(x)*tan(x))=1+2/2!*x^2+12/4!*x^4+280/6!*x^6+7952/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012444 extends EgfSequence {

  /** Construct the sequence. */
  public A012444() {
    super(0, 2, "exp((atan(x)*tan(x)))");
  }
}
