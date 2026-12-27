package irvine.oeis.a367;

import irvine.math.lattice.Lattices;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.GreedySpiralWalk;
import irvine.oeis.a305.A305575;
import irvine.oeis.a307.A307110;
import irvine.oeis.a308.A308081;

/**
 * A367150 Results of the strip bijection as described in A307110 with subsequent reassignment of the pair connections at all locations, in which 4 points of a unit square in one grid are mapped to a unit square in the other (rotated by Pi/4) grid in such a way that the maximum distance of the two points in the 4 assigned pairs is minimized.
 * @author Gregory Morse
 */
public class A367150 extends A305575 {

  private final DirectSequence mRank = DirectSequence.create(new A308081());
  private final int mSector;

  /**
   * Select the strip symmetry.
   * @param sector 0 for no symmetry, 1 or -1 for complementary octants
   */
  protected A367150(final int sector) {
    mSector = sector;
  }

  /** Construct the sequence. */
  public A367150() {
    this(0);
  }

  private static long[] strip(final long x, final long y, final int sector) {
    // Conjugating by a quarter turn exchanges the two strip directions.
    if (sector == 0 || sector * (x * x - y * y - 2 * x * y) >= 0) {
      return A307110.match(x, y);
    }
    final long[] p = A307110.match(-y, x);
    return new long[] {p[1], -p[0]};
  }

  // Squared separation from the image rotated back by Pi/4 is a - b sqrt(2).
  private static boolean greater(final long a, final long b) {
    if (a < 0 && b >= 0 || a > 0 && b <= 0) {
      return a > 0;
    }
    return b < 0 ? a * a < 2 * b * b : a * a > 2 * b * b;
  }

  private static long[] maximum(final long[] x, final long[] y, final long[][] p, final int shift) {
    long bestA = 0;
    long bestB = 0;
    for (int k = 0; k < 4; ++k) {
      final long u = p[(k + shift) & 3][0];
      final long v = p[(k + shift) & 3][1];
      final long a = x[k] * x[k] + y[k] * y[k] + u * u + v * v;
      final long b = (x[k] - y[k]) * u + (x[k] + y[k]) * v;
      if (k == 0 || greater(a - bestA, b - bestB)) {
        bestA = a;
        bestB = b;
      }
    }
    return new long[] {bestA, bestB};
  }

  static long[] minimize(final long i, final long j, final int sector) {
    final long[] origin = strip(i, j, sector);
    for (int r = 0; r < 4; ++r) {
      final int dx = r == 0 ? 1 : r == 2 ? -1 : 0;
      final int dy = r == 1 ? 1 : r == 3 ? -1 : 0;
      final long[] x = {i, i + dx, i + dx - dy, i - dy};
      final long[] y = {j, j + dy, j + dy + dx, j + dx};
      final long[][] p = {origin, strip(x[1], y[1], sector), strip(x[2], y[2], sector), strip(x[3], y[3], sector)};
      boolean square = true;
      for (int k = 1; k < 4; ++k) {
        final long u = p[k][0] - origin[0];
        final long v = p[k][1] - origin[1];
        square &= u * u + v * v == (k == 2 ? 2 : 1);
      }
      if (square && p[1][0] + p[3][0] == origin[0] + p[2][0] && p[1][1] + p[3][1] == origin[1] + p[2][1]) {
        long[] best = maximum(x, y, p, 0);
        int index = 0;
        for (int shift = 1; shift < 4; ++shift) {
          final long[] d = maximum(x, y, p, shift);
          if (greater(best[0] - d[0], best[1] - d[1])) {
            best = d;
            index = shift;
          }
        }
        return p[index];
      }
    }
    return origin;
  }

  @Override
  protected Z value(final long x, final long y) {
    final long[] p = minimize(x, y, mSector);
    return mRank.a(GreedySpiralWalk.number(Lattices.Z2, Lattices.Z2.toPoint(p)));
  }
}
