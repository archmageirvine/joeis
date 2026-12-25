package irvine.oeis.a316;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A316989 Irregular triangle read by rows: row n consists of the coefficients in the expansion of the polynomial (x^2 + 4*x + 3)*(x + 1)^(2*n) + (x^2 - 1)*(x^2 + 3*x + 3).
 * @author Gregory Morse
 */
public class A316989 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A316989() {
    super(0, 0, n -> RING.add(RING.multiply(Polynomial.create(3, 4, 1), power(Polynomial.create(1, 1), 2 * n)), Polynomial.create(-3, -3, 2, 3, 1)));
  }
}
