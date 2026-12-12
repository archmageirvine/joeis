package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent checks of lattice genus averages.
 * @author Gregory Morse
 */
public class AverageUnimodularThetaSeriesTest extends TestCase {

  public void testDimensionNine() {
    // The two lattices are Z^9 and Z + E8. Their inverse group sizes have ratio 15:2.
    final int n = 48;
    final PolynomialRing<Z> ring = new PolynomialRing<>(Integers.SINGLETON);
    final Polynomial<Z> theta = ThetaFunctions.theta3z(n);
    final Polynomial<Z> integerLattice = ring.pow(theta, 9, n);
    final long[] coefficients = new long[n + 1];
    coefficients[0] = 1;
    for (int j = 1; 2 * j <= n; ++j) {
      coefficients[2 * j] = Functions.SIGMA.z(3, j).longValueExact() * 240;
    }
    final Polynomial<Z> other = ring.multiply(theta, Polynomial.create(coefficients), n);
    final Sequence a = new AverageUnimodularThetaSeries(9, 17);
    for (int j = 0; j <= n; ++j) {
      assertEquals(integerLattice.coeff(j).multiply(15).add(other.coeff(j).multiply2()), a.next());
    }
  }

  public void testDimensionTwelve() {
    final int n = 48;
    final PolynomialRing<Z> ring = new PolynomialRing<>(Integers.SINGLETON);
    final Polynomial<Z> theta = ThetaFunctions.theta3z(n);
    final Polynomial<Z> delta = ThetaFunctions.delta8(2 * n).toPolynomial();
    final Polynomial<Z> product = ring.multiply(ring.pow(theta, 4, n), delta, n);
    final Polynomial<Z> series = ring.subtract(ring.pow(theta, 12, n), ring.multiply(product, Z.valueOf(16)));
    final Sequence a = new AverageUnimodularThetaSeries(12, 1);
    for (int j = 0; j <= n; ++j) {
      assertEquals(series.coeff(j), a.next());
    }
    assertEquals(Z.valueOf(264), series.coeff(2));
  }
}
