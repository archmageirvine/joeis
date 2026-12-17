package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013115 log(arcsinh(x)+cos(x)) = x-2/2!*x^2+4/3!*x^3-16/4!*x^4+88/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013115 extends EgfSequence {

  /** Construct the sequence. */
  public A013115() {
    super(0, "log((asinh(x)+cos(x)))");
  }
}
