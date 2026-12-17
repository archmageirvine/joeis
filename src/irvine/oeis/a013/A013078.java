package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013078 cosh(arcsinh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+27/4!*x^4-150/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013078 extends EgfSequence {

  /** Construct the sequence. */
  public A013078() {
    super(0, "cosh((asinh(x)+log(1+x)))");
  }
}
