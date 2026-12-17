package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012852 sech(sec(x)*arctanh(x))=1-1/2!*x^2-15/4!*x^4-225/6!*x^6+3297/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012852 extends EgfSequence {

  /** Construct the sequence. */
  public A012852() {
    super(0, 2, "sech((sec(x)*atanh(x)))");
  }
}
