package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013061 cos(sinh(x)+arctan(x))=1-4/2!*x^2+24/4!*x^4-534/6!*x^6+27272/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013061 extends EgfSequence {

  /** Construct the sequence. */
  public A013061() {
    super(0, 2, "cos((sinh(x)+atan(x)))");
  }
}
