package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013108 cos(arcsinh(x)+arctan(x))=1-4/2!*x^2+40/4!*x^4-1030/6!*x^6+51160/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013108 extends EgfSequence {

  /** Construct the sequence. */
  public A013108() {
    super(0, 2, "cos((asinh(x)+atan(x)))");
  }
}
