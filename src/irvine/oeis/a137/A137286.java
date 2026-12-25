package irvine.oeis.a137;

import irvine.oeis.triangle.IntegralPolynomialRecurrenceTriangle;

/**
 * A137286 Triangle of coefficients of a version of the Hermite polynomials defined by P(x, n) = x*P(x, n - 1) - n*P(x, n - 2).
 * @author Gregory Morse
 */
public class A137286 extends IntegralPolynomialRecurrenceTriangle {
  /** Construct the sequence. */
  public A137286() {
    super(0, 1, n -> 0, n -> n);
  }
}
