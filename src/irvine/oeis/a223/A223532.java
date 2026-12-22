package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223532 Triangle S(n,k) by rows: coefficients of 6^(n/2)*(x^(5/6)*d/dx)^n when n=0,2,4,6,...
 * @author Gregory Morse
 */
public class A223532 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223532() {
    super(1, 6, 0, 2);
  }
}
