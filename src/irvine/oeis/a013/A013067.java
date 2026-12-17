package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013067 sech(sinh(x)+arctan(x))=1-4/2!*x^2+88/4!*x^4-5014/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013067 extends EgfSequence {

  /** Construct the sequence. */
  public A013067() {
    super(0, 2, "sech((sinh(x)+atan(x)))");
  }
}
