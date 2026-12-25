package irvine.oeis.a277;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A277950 Triangle read by rows, in which row n gives coefficients in expansion of ((x^n - 1)/(x - 1))^5.
 * @author Gregory Morse
 */
public class A277950 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A277950() {
    super(1, 1, n -> power(geometric(n), 5));
  }
}
