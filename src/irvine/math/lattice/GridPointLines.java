package irvine.math.lattice;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts of lines and collinear triples in a rectangular grid of points.
 * @author Gregory Morse
 */
public final class GridPointLines {

  private GridPointLines() {
  }

  private static long placements(final int side, final long step) {
    final long q = (side - 1) / step;
    return q * side - step * q * (q + 1) / 2;
  }

  private static Z segments(final int n, final int k, final int distance) {
    // Orient nonvertical directions to the right; the two nonzero slopes
    // for a primitive direction with positive coordinates contribute equally.
    final long axes = (long) Math.max(n - distance, 0) * k + (long) Math.max(k - distance, 0) * n;
    Z slopes = Z.ZERO;
    for (int d = 1, limit = (Math.min(n, k) - 1) / distance; d <= limit; ++d) {
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        final long step = (long) distance * d;
        slopes = slopes.add(Z.valueOf(placements(n, step)).multiply(placements(k, step)).multiply(mu));
      }
    }
    return slopes.multiply2().add(axes);
  }

  /**
   * Return the number of lines through at least two grid points.
   * @param n number of grid rows
   * @param k number of grid columns
   * @return the number of lines
   */
  public static Z lines(final int n, final int k) {
    return segments(n, k, 1).subtract(segments(n, k, 2));
  }

  /**
   * Return the number of lines through exactly m grid points.
   * @param n number of grid rows
   * @param k number of grid columns
   * @param m number of points on the line, at least two
   * @return the number of lines
   */
  public static Z lines(final int n, final int k, final int m) {
    // A line with l grid points contains max(0,l-d) segments of length d
    // in the primitive direction; take the second difference at d=m.
    return segments(n, k, m - 1).subtract(segments(n, k, m).multiply2()).add(segments(n, k, m + 1));
  }

  /**
   * Return the number of collinear triples of distinct grid points.
   * @param n number of grid rows
   * @param k number of grid columns
   * @return the number of collinear triples
   */
  public static Z collinearTriples(final int n, final int k) {
    if (n <= 0 || k <= 0) {
      return Z.ZERO;
    }
    // For given extreme points, the number of eligible middle points is
    // gcd(dx,dy)-1 = sum of phi(d) over common divisors d > 1.
    Z slopes = Z.ZERO;
    for (int d = 2, limit = Math.min(n, k) - 1; d <= limit; ++d) {
      slopes = slopes.add(Z.valueOf(placements(n, d)).multiply(placements(k, d)).multiply(Functions.PHI.l(d)));
    }
    return slopes.multiply2().add(Binomial.binomial(n, 3).multiply(k)).add(Binomial.binomial(k, 3).multiply(n));
  }

  /**
   * Return the number of noncollinear triples of distinct grid points.
   * @param n number of grid rows
   * @param k number of grid columns
   * @return the number of triangles
   */
  public static Z triangles(final int n, final int k) {
    return n <= 0 || k <= 0 ? Z.ZERO : Binomial.binomial((long) n * k, 3).subtract(collinearTriples(n, k));
  }
}
