package irvine.oeis.a199;

import irvine.oeis.triangle.IntegralPolynomialRecurrenceTriangle;

/**
 * A199577 Coefficient triangle of the associated Laguerre polynomials of order 1.
 * @author Gregory Morse
 */
public class A199577 extends IntegralPolynomialRecurrenceTriangle {
  /** Construct the sequence. */
  public A199577() {
    super(-3, 1, n -> -2L * n - 1, n -> (long) n * n);
  }
}
