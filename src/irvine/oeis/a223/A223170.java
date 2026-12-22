package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223170 Triangle S(n,k) by rows: coefficients of 4^((n-1)/2)*(x^(1/4)*d/dx)^n when n is odd, and of 4^(n/2)*(x^(3/4)*d/dx)^n when n is even.
 * @author Gregory Morse
 */
public class A223170 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223170() {
    super(0, 4, 1, 1);
  }
}
