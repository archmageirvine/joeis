package irvine.oeis.a223;

import irvine.oeis.triangle.FractionalDerivativeRows;

/**
 * A223526 Triangle S(n,k) by rows: coefficients of 3^(n/2)*(x^(2/3)*d/dx)^n when n=0,2,4,6,...
 * @author Gregory Morse
 */
public class A223526 extends FractionalDerivativeRows {

  /** Construct the sequence. */
  public A223526() {
    super(1, 3, 0, 2);
  }
}
