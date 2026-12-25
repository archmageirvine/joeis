package irvine.oeis.a109;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A109439 Triangle read by rows, in which row n gives coefficients in expansion of ((1 - x^n)/(1 - x))^3.
 * @author Gregory Morse
 */
public class A109439 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A109439() {
    super(1, 1, n -> power(geometric(n), 3));
  }
}
