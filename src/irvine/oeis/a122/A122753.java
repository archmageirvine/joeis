package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A122753 Triangle of coefficients of (1 - x)^n*B_n(x/(1 - x)), where B_n(x) is the n-th Bell polynomial.
 * @author Gregory Morse
 */
public class A122753 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A122753() {
    super(0, 0, n -> sum(0, n, k -> RING.multiply(power(Polynomial.create(1, -1), n - k), Functions.STIRLING2.z(n, k)).shift(k)));
  }
}
