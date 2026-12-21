package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223171 Triangle S(n,k) by rows: coefficients of 5^((n-1)/2)*(x^(1/5)*d/dx)^n when n is odd, and of 5^(n/2)*(x^(4/5)*d/dx)^n when n is even.
 * @author Gregory Morse
 */
public class A223171 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223171() {
    super(0, 5, 1, 1);
  }
}
