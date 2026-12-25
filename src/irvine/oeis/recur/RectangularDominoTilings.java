package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.TrigonometricRootProducts;
import irvine.oeis.TrigonometricRootProducts.Spectrum;

/**
 * Counts domino tilings of rectangular grids by the cosine product formula.
 * @author Gregory Morse
 */
public final class RectangularDominoTilings {

  private RectangularDominoTilings() { }

  private static Spectrum spectrum(final int n) {
    return (n & 1) == 0 ? Spectrum.ODD_COS : Spectrum.HALF_SIN;
  }

  /**
   * Count domino tilings of an m by n rectangle.
   * @param m first side length
   * @param n second side length
   * @return the number of tilings
   */
  public static Z count(final int m, final int n) {
    if ((m & n & 1) != 0) {
      return Z.ZERO;
    }
    final int a = Math.min(m, n);
    final int b = Math.max(m, n);
    return TrigonometricRootProducts.sums((a + 1) / 2, spectrum(a), (b + 1) / 2, spectrum(b), 0);
  }
}
