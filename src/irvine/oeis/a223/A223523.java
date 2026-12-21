package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223523 Triangle S(n, k) by rows: coefficients of 2^((n-1)/2)*(x^(1/2)*d/dx)^n, where n = 1, 3, 5, ...
 * @author Gregory Morse
 */
public class A223523 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223523() {
    super(0, 2, 1, 2);
  }
}
