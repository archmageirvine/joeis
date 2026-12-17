package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012754 exp(arctanh(x)*tanh(x)) = 1+2/2!*x^2+12/4!*x^4+280/6!*x^6+13328/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012754 extends EgfSequence {

  /** Construct the sequence. */
  public A012754() {
    super(0, 2, "exp((atanh(x)*tanh(x)))");
  }
}
