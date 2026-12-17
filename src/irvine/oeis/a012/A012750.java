package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012750 exp(arctanh(x)*sinh(x)) = 1+2/2!*x^2+24/4!*x^4+670/6!*x^6+34664/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012750 extends EgfSequence {

  /** Construct the sequence. */
  public A012750() {
    super(0, 2, "exp((atanh(x)*sinh(x)))");
  }
}
