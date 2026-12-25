package irvine.oeis.a274;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A274888 Triangle read by rows: the q-analog of the swinging factorial which is defined as q-multinomial([floor(n/2), n mod 2, floor(n/2)]).
 * @author Gregory Morse
 */
public class A274888 extends FinitePolynomialRows {

  private static Polynomial<Z> gaussian(final int n, final int k) {
    return Polynomial.create(GaussianBinomialPolynomials.polynomial(n, k, Integer.MAX_VALUE));
  }

  /** Construct the sequence. */
  public A274888() {
    super(0, 0, n -> (n & 1) == 0 ? gaussian(n, n / 2) : RING.multiply(gaussian(n - 1, n / 2), geometric(n)));
  }
}
