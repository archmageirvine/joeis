package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013103 exp(arcsinh(x)+arctan(x))=1+2*x+4/2!*x^2+5/3!*x^3-8/4!*x^4-55/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013103 extends EgfSequence {

  /** Construct the sequence. */
  public A013103() {
    super(0, "exp((asinh(x)+atan(x)))");
  }
}
