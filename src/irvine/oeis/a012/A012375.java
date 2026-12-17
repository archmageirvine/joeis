package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012375 exp(tan(x)*arcsin(x))=1+2/2!*x^2+24/4!*x^4+670/6!*x^6+33320/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012375 extends EgfSequence {

  /** Construct the sequence. */
  public A012375() {
    super(0, 2, "exp((tan(x)*asin(x)))");
  }
}
