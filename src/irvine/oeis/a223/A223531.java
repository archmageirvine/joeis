package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223531 Triangle S(n,k) by rows: coefficients of 6^((n-1)/2)*(x^(1/6)*d/dx)^n when n=1,3,5,...
 * @author Gregory Morse
 */
public class A223531 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223531() {
    super(1, 6, 1, 2);
  }
}
