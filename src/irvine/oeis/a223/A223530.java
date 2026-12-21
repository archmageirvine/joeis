package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223530 Triangle S(n,k) by rows: coefficients of 5^(n/2)*(x^(4/5)*d/dx)^n when n=0,2,4,6,...
 * @author Gregory Morse
 */
public class A223530 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223530() {
    super(1, 5, 0, 2);
  }
}
