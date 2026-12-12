package irvine.oeis;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts.Spectrum;
import junit.framework.TestCase;

/**
 * Tests exact root products against scalar trigonometric evaluations at small sizes.
 * @author Gregory Morse
 */
public class TrigonometricRootProductsTest extends TestCase {

  private static double oddSin(final int j, final int n) {
    final double s = Math.sin(Math.PI * j / (2 * n + 1));
    return 4 * s * s;
  }

  private static double oddCos(final int j, final int n) {
    final double c = Math.cos(Math.PI * j / (2 * n + 1));
    return 4 * c * c;
  }

  public void testPairProducts() {
    for (int n = 0; n <= 3; ++n) {
      for (int k = 0; k <= 3; ++k) {
        double sum = 1;
        double product = 1;
        for (int i = 1; i <= n; ++i) {
          for (int j = 1; j <= k; ++j) {
            sum *= oddSin(i, n) + oddCos(j, k);
            product *= 16 - oddSin(i, n) * oddCos(j, k);
          }
        }
        assertEquals(Z.valueOf(Math.round(sum)),
          TrigonometricRootProducts.sums(n, Spectrum.ODD_SIN, k, Spectrum.ODD_COS, 0));
        assertEquals(Z.valueOf(Math.round(product)),
          TrigonometricRootProducts.products(n, Spectrum.ODD_SIN, k, Spectrum.ODD_COS, -1));
      }
    }
    assertEquals(Z.valueOf(19), TrigonometricRootProducts.distinctProducts(3, Spectrum.HALF_SIN, 1));
  }

  public void testPolynomialAndTriple() {
    final Polynomial<Z> p = TrigonometricRootProducts.powerProduct(2, Spectrum.ODD_COS, 3);
    assertEquals(Polynomial.create(1, 18, 1), p);
    assertEquals(Z.valueOf(7486875), TrigonometricRootProducts.tripleSums(2, Spectrum.ODD_SIN));
  }
}
