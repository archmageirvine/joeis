package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013041 cosh(sinh(x)+arcsin(x))=1+4/2!*x^2+32/4!*x^4+544/6!*x^6+17536/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013041 extends EgfSequence {

  /** Construct the sequence. */
  public A013041() {
    super(0, 2, "cosh((sinh(x)+asin(x)))");
  }
}
