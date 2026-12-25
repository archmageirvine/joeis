package irvine.oeis.a274;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A274885 Coefficients of some q-polynomials, P_n(q) = q_factorial(n+1) / (q_factorial([n/2]) * q_factorial([(n+2)/2])) with [.] the floor function.
 * @author Gregory Morse
 */
public class A274885 extends FinitePolynomialRows {

  private static Polynomial<Z> gaussian(final int n, final int k) {
    return Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, Integer.MAX_VALUE));
  }

  /** Construct the sequence. */
  public A274885() {
    super(0, 0, n -> (n & 1) == 0 ? gaussian(n + 1, n / 2) : RING.multiply(gaussian(n, n / 2), geometric(n + 1)));
  }
}
