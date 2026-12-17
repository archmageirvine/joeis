package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012839 sech(sec(x)*tanh(x))=1-1/2!*x^2+1/4!*x^4-97/6!*x^6+2945/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012839 extends EgfSequence {

  /** Construct the sequence. */
  public A012839() {
    super(0, 2, "sech((sec(x)*tanh(x)))");
  }
}
