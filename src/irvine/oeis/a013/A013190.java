package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013190 log(cosh(x)+arcsinh(x))=x-2/3!*x^3+8/4!*x^4-12/5!*x^5-48/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013190 extends EgfSequence {

  /** Construct the sequence. */
  public A013190() {
    super(0, "log((cosh(x)+asinh(x)))");
  }
}
