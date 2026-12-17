package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012845 cos(sec(x)*arctanh(x))=1-1/2!*x^2-19/4!*x^4-565/6!*x^6-24743/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012845 extends EgfSequence {

  /** Construct the sequence. */
  public A012845() {
    super(0, 2, "cos((sec(x)*atanh(x)))");
  }
}
