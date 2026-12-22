package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223529 Triangle S(n,k) by rows: coefficients of 5^((n-1)/2)*(x^(1/5)*d/dx)^n when n=1,3,5,...
 * @author Gregory Morse
 */
public class A223529 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223529() {
    super(1, 5, 1, 2);
  }
}
