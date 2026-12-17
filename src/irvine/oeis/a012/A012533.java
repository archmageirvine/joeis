package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012533 exp(sinh(x)*arcsin(x))=1+2/2!*x^2+20/4!*x^4+440/6!*x^6+17488/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012533 extends EgfSequence {

  /** Construct the sequence. */
  public A012533() {
    super(0, 2, "exp((sinh(x)*asin(x)))");
  }
}
