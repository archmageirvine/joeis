package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013081 log(arcsinh(x)+exp(x))=2*x-3/2!*x^2+10/3!*x^3-50/4!*x^4+348/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013081 extends EgfSequence {

  /** Construct the sequence. */
  public A013081() {
    super(0, "log((asinh(x)+exp(x)))");
  }
}
