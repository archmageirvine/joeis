package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013030 cos(sinh(x)+sin(x))=1-4/2!*x^2+16/4!*x^4-88/6!*x^6+1152/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013030 extends EgfSequence {

  /** Construct the sequence. */
  public A013030() {
    super(0, 2, "cos((sinh(x)+sin(x)))");
  }
}
