package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012420 exp(arctan(x)*sin(x))=1+2/2!*x^2-50/6!*x^6+56/8!*x^8+27178/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012420 extends EgfSequence {

  /** Construct the sequence. */
  public A012420() {
    super(0, 2, "exp((atan(x)*sin(x)))");
  }
}
