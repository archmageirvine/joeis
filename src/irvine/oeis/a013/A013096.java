package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013096 cos(arcsinh(x)+tan(x))=1-4/2!*x^2+8/4!*x^4-214/6!*x^6+8632/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013096 extends EgfSequence {

  /** Construct the sequence. */
  public A013096() {
    super(0, 2, "cos((asinh(x)+tan(x)))");
  }
}
