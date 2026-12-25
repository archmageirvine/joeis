package irvine.oeis.a277;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A277951 Triangle read by rows, in which row n gives coefficients in expansion of ((x^n - 1)/(x - 1))^6.
 * @author Gregory Morse
 */
public class A277951 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A277951() {
    super(1, 1, n -> power(geometric(n), 6));
  }
}
