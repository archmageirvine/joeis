package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012544 sech(sinh(x)*arcsin(x))=1-12/4!*x^4-240/6!*x^6+1680/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012544 extends EgfSequence {

  /** Construct the sequence. */
  public A012544() {
    super(0, 2, "sech((sinh(x)*asin(x)))");
  }
}
