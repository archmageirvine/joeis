package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013089 cos(arcsinh(x)+arcsin(x))=1-4/2!*x^2+16/4!*x^4-280/6!*x^6+8320/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013089 extends EgfSequence {

  /** Construct the sequence. */
  public A013089() {
    super(0, 2, "cos((asinh(x)+asin(x)))");
  }
}
