package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223527 Triangle S(n,k) by rows: coefficients of 4^((n-1)/2)*(x^(1/4)*d/dx)^n when n=1,3,5,...
 * @author Gregory Morse
 */
public class A223527 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223527() {
    super(1, 4, 1, 2);
  }
}
