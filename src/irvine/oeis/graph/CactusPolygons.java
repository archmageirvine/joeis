package irvine.oeis.graph;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * Dihedral symmetry corrections for counting unrooted cacti.
 * @author Gregory Morse
 */
public final class CactusPolygons {

  private static final SeriesRing<Z> RING = SeriesRing.SZ;

  private CactusPolygons() { }

  /**
   * Polygon-rooted minus incident vertex-polygon rooted cacti.
   * @param rooted rooted series excluding the weight of the attachment vertex
   * @param k polygon size
   * @return the correction excluding the weight of the polygon
   */
  public static Series<Z> correction(final Series<Z> rooted, final int k) {
    final Series<Z> all = RING.pow(rooted, k);
    Series<Z> rotations = RING.zero();
    for (int d = 2; d <= k; ++d) {
      if (k % d == 0) {
        final Series<Z> fixed = RING.pow(RING.substitute(rooted, d), k / d);
        rotations = RING.add(rotations, RING.multiply(RING.subtract(fixed, all), Functions.PHI.z(d)));
      }
    }
    // The two kinds of reflection for even k have different fixed points.
    if ((k & 1) == 0) {
      final Series<Z> pairs = RING.substitute(rooted, 2);
      final Series<Z> diff = RING.multiply(RING.subtract(pairs, RING.square(rooted)), RING.pow(pairs, k / 2 - 1));
      rotations = RING.add(rotations, RING.multiply(diff, Z.valueOf(k / 2)));
    }
    return RING.divide(rotations, Z.valueOf(2L * k));
  }
}
