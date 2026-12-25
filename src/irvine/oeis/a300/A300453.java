package irvine.oeis.a300;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A300453 Irregular triangle read by rows: row n consists of the coefficients of the expansion of the polynomial (x + 1)^n + x^2 - 1.
 * @author Gregory Morse
 */
public class A300453 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A300453() {
    super(0, 0, n -> RING.add(power(Polynomial.create(1, 1), n), Polynomial.create(-1, 0, 1)));
  }
}
