package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223524 Triangle S(n, k) by rows: coefficients of 2^(n/2)*(x^(1/2)*d/dx)^n, where n = 0, 2, 4, 6, ...
 * @author Gregory Morse
 */
public class A223524 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223524() {
    super(0, 2, 0, 2);
  }
}
