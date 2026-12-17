package irvine.oeis.a079;

import irvine.oeis.gf.FibonacciDerivativeSequence;

/**
 * A079045 Coefficients of the polynomials in the numerator of the generating function f(x)=(x-x^2)/(x^3-2x^2-2x+1) for F(n)^2, (where F(n) is the Fibonacci sequence) and its successive derivatives starting with the constant.
 * @author Sean A. Irvine
 */
public class A079045 extends FibonacciDerivativeSequence {

  /** Construct the sequence. */
  public A079045() {
    super(true, false);
  }
}
