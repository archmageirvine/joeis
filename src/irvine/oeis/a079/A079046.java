package irvine.oeis.a079;

import irvine.oeis.gf.FibonacciDerivativeSequence;

/**
 * A079046 Coefficients of the polynomials in the numerator of the generating function f(x)=(x-x^2)/(x^3-2x^2-2x+1) for F(n)^2, (where F(n) is the Fibonacci sequence) and its successive derivatives starting with the highest power of x.
 * @author Sean A. Irvine
 */
public class A079046 extends FibonacciDerivativeSequence {

  /** Construct the sequence. */
  public A079046() {
    super(true, true);
  }
}
