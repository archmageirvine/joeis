package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A133333 Irregular triangle read by rows: coefficients of polynomial (x^(n-1) - (1+x+...+x^(n-2))) ^ (n+1).
 * @author Gregory Morse
 */
public class A133333 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A133333() {
    super(1, 1, n -> power(RING.subtract(RING.monomial(Z.ONE, n - 1), geometric(n - 1)), n + 1));
  }
}
