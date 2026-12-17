package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013037 cos(sinh(x)+arcsin(x))=1-4/2!*x^2+96/6!*x^6+896/8!*x^8-9344/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013037 extends EgfSequence {

  /** Construct the sequence. */
  public A013037() {
    super(0, 2, "cos((sinh(x)+asin(x)))");
  }
}
