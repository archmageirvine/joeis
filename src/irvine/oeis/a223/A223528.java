package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223528 Triangle S(n,k) by rows: coefficients of 4^(n/2)*(x^(3/4)*d/dx)^n when n=0,2,4,6,...
 * @author Gregory Morse
 */
public class A223528 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223528() {
    super(1, 4, 0, 2);
  }
}
