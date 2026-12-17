package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012572 exp(arcsinh(x)*log(x+1))=1+2/2!*x^2-3/3!*x^3+16/4!*x^4-80/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012572 extends EgfSequence {

  /** Construct the sequence. */
  public A012572() {
    super(0, "exp((asinh(x)*log(1+x)))");
  }
}
