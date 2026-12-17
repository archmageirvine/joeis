package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012947 sech(tan(x)+sin(x))=1-4/2!*x^2+72/4!*x^4-3318/6!*x^6+283640/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012947 extends EgfSequence {

  /** Construct the sequence. */
  public A012947() {
    super(0, 2, "sech((tan(x)+sin(x)))");
  }
}
