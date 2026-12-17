package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013082 exp(arcsinh(x)+sin(x))=1+2*x+4/2!*x^2+6/3!*x^3-38/5!*x^5-96/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013082 extends EgfSequence {

  /** Construct the sequence. */
  public A013082() {
    super(0, "exp((asinh(x)+sin(x)))");
  }
}
