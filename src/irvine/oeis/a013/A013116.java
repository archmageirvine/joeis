package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013116 exp(arcsinh(x)+sinh(x))=1+2*x+4/2!*x^2+8/3!*x^3+16/4!*x^4+42/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013116 extends EgfSequence {

  /** Construct the sequence. */
  public A013116() {
    super(0, "exp((asinh(x)+sinh(x)))");
  }
}
