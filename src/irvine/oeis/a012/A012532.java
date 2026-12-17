package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012532 sech(sinh(x)*sin(x)) = 1-12/4!*x^4+8848/8!*x^8-45051072/12!*x^12...
 * @author Sean A. Irvine
 */
public class A012532 extends EgfSequence {

  /** Construct the sequence. */
  public A012532() {
    super(0, 4, "sech((sinh(x)*sin(x)))");
  }
}
