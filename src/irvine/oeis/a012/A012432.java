package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012432 exp(arctan(x)*arcsin(x))=1+2/2!*x^2+8/4!*x^4+158/6!*x^6+4104/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012432 extends EgfSequence {

  /** Construct the sequence. */
  public A012432() {
    super(0, 2, "exp((atan(x)*asin(x)))");
  }
}
