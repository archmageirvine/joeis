package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223172 Triangle S(n,k) by rows: coefficients of 6^((n-1)/2)*(x^(1/6)*d/dx)^n when n is odd, and of 6^(n/2)*(x^(5/6)*d/dx)^n when n is even.
 * @author Gregory Morse
 */
public class A223172 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223172() {
    super(0, 6, 1, 1);
  }
}
