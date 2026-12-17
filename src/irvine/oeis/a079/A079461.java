package irvine.oeis.a079;

import irvine.oeis.gf.FibonacciDerivativeSequence;

/**
 * A079461 Coefficients of the polynomials in the numerator of the generating function x/(1-x-x^2) for the Fibonacci sequence and its successive derivatives starting with the constant.
 * @author Sean A. Irvine
 */
public class A079461 extends FibonacciDerivativeSequence {

  /** Construct the sequence. */
  public A079461() {
    super(false, false);
  }
}
