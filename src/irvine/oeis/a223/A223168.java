package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223168 Triangle S(n, k) by rows: coefficients of 2^((n-1)/2)*(x^(1/2)*d/dx)^n when n is odd, and of 2^(n/2)*(x^(1/2)*d/dx)^n when n is even.
 * @author Gregory Morse
 */
public class A223168 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223168() {
    super(0, 2, 1, 1);
  }
}
