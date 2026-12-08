package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks connected-shape and budget transfers against explicit binary grids.
 * @author Gregory Morse
 */
public class EqualNeighborEnergySequenceTest extends TestCase {
  private static boolean valid(final int grid, final int n) {
    for (int p = 0; p < n * n; ++p) {
      final int x = (grid >>> p) & 1;
      if (!(p >= n && ((grid >>> (p - n)) & 1) == x
        || p < (n - 1) * n && ((grid >>> (p + n)) & 1) == x
        || p % n > 0 && ((grid >>> (p - 1)) & 1) == x
        || p % n + 1 < n && ((grid >>> (p + 1)) & 1) == x)) {
        return false;
      }
    }
    return true;
  }

  public void testLiteral() {
    for (int energy = 5; energy <= 7; ++energy) {
      final EqualNeighborEnergyShapes shapes = new EqualNeighborEnergyShapes(energy);
      for (int n = 2; n <= 4; ++n) {
        int expected = 0;
        for (int grid = 0; grid < 1 << (n * n); ++grid) {
          if (Integer.bitCount(grid) == energy && valid(grid, n)) {
            ++expected;
          }
        }
        assertEquals(Z.valueOf(expected), shapes.count(n));
        assertEquals(Z.valueOf(expected), new EqualNeighborEnergyFrontier(n, energy).count());
      }
    }
  }

  public void testTwoSquares() {
    final EqualNeighborEnergyShapes shapes = new EqualNeighborEnergyShapes(8);
    for (int n = 2; n <= 5; ++n) {
      assertEquals(new EqualNeighborEnergyFrontier(n, 8).count(), shapes.count(n));
    }
  }

  public void testNonbinaryShapes() {
    final EqualNeighborEnergyShapes shapes = new EqualNeighborEnergyShapes(11, true);
    for (int n = 2; n <= 5; ++n) {
      assertEquals(new EqualNeighborEnergyFrontier(n, 11).count(),
        new EqualNeighborEnergyFrontier(n, 11, true).count().add(shapes.count(n)));
    }
  }
}
