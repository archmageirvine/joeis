package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223169 Triangle S(n,k) by rows: coefficients of 3^((n-1)/2)*(x^(1/3)*d/dx)^n when n is odd, and of 3^(n/2)*(x^(2/3)*d/dx)^n when n is even.
 * @author Gregory Morse
 */
public class A223169 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223169() {
    super(0, 3, 1, 1);
  }
}
