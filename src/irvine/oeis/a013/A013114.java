package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013114 sech(arcsinh(x)+arctan(x))=1-4/2!*x^2+104/4!*x^4-6790/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013114 extends EgfSequence {

  /** Construct the sequence. */
  public A013114() {
    super(0, 2, "sech((asinh(x)+atan(x)))");
  }
}
