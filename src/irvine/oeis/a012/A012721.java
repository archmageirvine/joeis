package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012721 exp(arctanh(x)*sin(x))=1+2/2!*x^2+16/4!*x^4+350/6!*x^6+16280/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012721 extends EgfSequence {

  /** Construct the sequence. */
  public A012721() {
    super(0, 2, "exp((atanh(x)*sin(x)))");
  }
}
