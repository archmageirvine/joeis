package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012158 sech(tan(sinh(x)))=1-1/2!*x^2-7/4!*x^4-73/6!*x^6-239/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012158 extends EgfSequence {

  /** Construct the sequence. */
  public A012158() {
    super(0, 2, "sech(tan(sinh(x)))");
  }
}
