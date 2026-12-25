package irvine.oeis.a277;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A277949 Triangle read by rows, in which row n gives coefficients in expansion of ((x^n - 1)/(x - 1))^4.
 * @author Gregory Morse
 */
public class A277949 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A277949() {
    super(1, 1, n -> power(geometric(n), 4));
  }
}
