package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013112 cosh(arcsinh(x)+arctan(x))=1+4/2!*x^2-8/4!*x^4+70/6!*x^6-920/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013112 extends EgfSequence {

  /** Construct the sequence. */
  public A013112() {
    super(0, 2, "cosh((asinh(x)+atan(x)))");
  }
}
