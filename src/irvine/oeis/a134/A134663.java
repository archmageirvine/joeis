package irvine.oeis.a134;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A134663 Triangle read by rows in which n-th row gives the expansion coefficients of (1+x+x^4)^n.
 * @author Gregory Morse
 */
public class A134663 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A134663() {
    super(0, 0, n -> power(Polynomial.create(1, 1, 0, 0, 1), n));
  }
}
