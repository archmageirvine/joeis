package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Monotone paths between opposite corners along the boundary of a box.
 * @author Gregory Morse
 */
public final class BoxBoundaryPaths {
  private static final SeriesRing<Z> RING = SeriesRing.SZ;

  private BoxBoundaryPaths() { }

  /**
   * Count paths whose vertices never have all coordinates strictly interior.
   * @param n side length
   * @param dimension dimension of the box
   * @return count
   */
  public static Z count(final int n, final int dimension) {
    if (n == 0 || dimension == 0) {
      return Z.ONE;
    }
    if (n == 1) {
      return Functions.FACTORIAL.z(dimension);
    }
    if (dimension == 1) {
      return Z.ZERO;
    }
    final List<Z> coefficients = new ArrayList<>();
    for (int j = 0; j < n; ++j) {
      coefficients.add(Binomial.binomial(n, j));
    }
    final Series<Z> b = RING.create(coefficients);
    final int k = dimension - 1;
    // At the first completed coordinate, at least one other coordinate
    // must still be untouched. Subtract prefixes with no untouched one.
    final Series<Z> valid = RING.subtract(RING.pow(b, k), RING.pow(RING.subtract(b, RING.one()), k));
    final long length = (long) n * k;
    Z total = Z.ZERO;
    for (long r = 0; r <= (long) (n - 1) * (k - 1); ++r) {
      total = total.add(valid.coeff(r).multiply(Functions.FACTORIAL.z(n + r - 1))
        .multiply(Functions.FACTORIAL.z(length - r)));
    }
    return total.multiply(dimension).divide(Functions.FACTORIAL.z(n - 1).multiply(Functions.FACTORIAL.z(n).pow(k)));
  }
}
