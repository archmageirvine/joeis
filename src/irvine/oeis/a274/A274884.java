package irvine.oeis.a274;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.CatalanQPolynomials;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A274884 Triangle read by rows, coefficients of q-polynomials representing the oscillating orbitals over n sectors as A274888(n) - 2*A274886(n), a q-analog of A232500.
 * @author Gregory Morse
 */
public class A274884 extends FinitePolynomialRows {

  private static Polynomial<Z> row(final int n) {
    final int k = n / 2;
    final Polynomial<Z> central = Polynomial.create(GaussianBinomialPolynomials.polynomial(2 * k, k, Integer.MAX_VALUE));
    final Polynomial<Z> swing = (n & 1) == 0 ? central : RING.multiply(central, geometric(n));
    return RING.subtract(swing, RING.multiply(CatalanQPolynomials.extended(n), Z.TWO));
  }

  /** Construct the sequence. */
  public A274884() {
    super(0, 0, A274884::row);
  }
}
