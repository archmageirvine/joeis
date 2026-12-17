package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012443 sech(arctan(x)*arcsin(x))=1-12/4!*x^4+120/6!*x^6-1008/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012443 extends EgfSequence {

  /** Construct the sequence. */
  public A012443() {
    super(0, 2, "sech((atan(x)*asin(x)))");
  }
}
