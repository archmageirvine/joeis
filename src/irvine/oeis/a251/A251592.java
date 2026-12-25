package irvine.oeis.a251;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A251592 Triangle of coefficients of polynomials P(n,t) related to the Mittag-Leffler function, where P(n,t) = Product_{k=0..n-2} n*t-k.
 * @author Gregory Morse
 */
public class A251592 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A251592() {
    super(1, 1, n -> product(0, n - 2, k -> Polynomial.create(-k, n)));
  }
}
