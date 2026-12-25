package irvine.oeis.a162;

import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A162499 Triangle read by rows in which row n gives coefficients of the expansion of the polynomial Product( (1-x^(3*k))/(1-x), k=1..n).
 * @author Gregory Morse
 */
public class A162499 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A162499() {
    super(0, 0, n -> product(1, n, k -> geometric(3 * k)));
  }
}
