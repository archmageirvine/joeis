package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012676 exp(tanh(x)*arctan(x))=1+2/2!*x^2-4/4!*x^4-40/6!*x^6+2704/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012676 extends EgfSequence {

  /** Construct the sequence. */
  public A012676() {
    super(0, 2, "exp((tanh(x)*atan(x)))");
  }
}
