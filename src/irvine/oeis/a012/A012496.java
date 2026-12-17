package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012496 exp(cos(x)*arctan(x))=1+x+1/2!*x^2-4/3!*x^3-19/4!*x^4+445/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012496 extends EgfSequence {

  /** Construct the sequence. */
  public A012496() {
    super(0, "exp((cos(x)*atan(x)))");
  }
}
