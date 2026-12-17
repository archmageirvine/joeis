package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012565 sech(sinh(x)*arctan(x))=1-12/4!*x^4+120/6!*x^6+1680/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012565 extends EgfSequence {

  /** Construct the sequence. */
  public A012565() {
    super(0, 2, "sech((sinh(x)*atan(x)))");
  }
}
