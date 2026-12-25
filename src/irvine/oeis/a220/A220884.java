package irvine.oeis.a220;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A220884 Triangle read by rows: row n gives coefficients of expansion of Product_{k=2..n} ((n+1-k)*x+k), starting with lowest power.
 * @author Gregory Morse
 */
public class A220884 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A220884() {
    super(0, 0, n -> product(2, n, k -> Polynomial.create(k, n + 1L - k)));
  }
}
