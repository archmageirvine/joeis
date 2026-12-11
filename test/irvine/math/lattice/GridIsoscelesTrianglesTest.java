package irvine.math.lattice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.LongOrderedPair;
import irvine.math.lattice.GridIsoscelesTriangles.Angle;
import irvine.math.z.Z;
import irvine.oeis.a187.A187452;
import junit.framework.TestCase;

/**
 * Tests for the isosceles triangle counters.
 * @author Gregory Morse
 */
public class GridIsoscelesTrianglesTest extends TestCase {

  private static int square(final int a) {
    return a * a;
  }

  private static int length(final int p, final int q, final int k) {
    return square(p / k - q / k) + square(p % k - q % k);
  }

  private static long brute(final int n, final int k, final Angle angle, final boolean distinct) {
    final int size = n * k;
    final Set<LongOrderedPair> lengths = new HashSet<>();
    long count = 0;
    for (int p = 0; p < size; ++p) {
      for (int q = p + 1; q < size; ++q) {
        for (int r = q + 1; r < size; ++r) {
          if ((q / k - p / k) * (r % k - p % k) == (r / k - p / k) * (q % k - p % k)) {
            continue;
          }
          final int[] side = {length(p, q, k), length(p, r, k), length(q, r, k)};
          Arrays.sort(side);
          if (side[0] != side[1] && side[1] != side[2]) {
            continue;
          }
          final int cmp = side[0] + side[1] - side[2];
          if (angle == Angle.ANY
              || (angle == Angle.ACUTE && cmp > 0)
              || (angle == Angle.RIGHT && cmp == 0)
              || (angle == Angle.OBTUSE && cmp < 0)) {
            ++count;
            if (distinct) {
              lengths.add(new LongOrderedPair(side[1], side[0] == side[1] ? side[2] : side[0]));
            }
          }
        }
      }
    }
    return distinct ? lengths.size() : count;
  }

  public void testRectangles() {
    for (final Angle angle : Angle.values()) {
      final GridIsoscelesTriangles.Rectangles rectangles = new GridIsoscelesTriangles.Rectangles(angle, false);
      for (int n = 1; n <= 6; ++n) {
        for (int k = 1; k <= 6; ++k) {
          assertEquals(Z.valueOf(brute(n, k, angle, false)), rectangles.count(n, k));
        }
      }
    }
  }

  public void testBoundingBoxes() {
    final GridIsoscelesTriangles.Rectangles boxes = new GridIsoscelesTriangles.Rectangles(Angle.ANY, true);
    final GridIsoscelesTriangles.Squares squares = new GridIsoscelesTriangles.Squares(Angle.ANY);
    for (int n = 1; n <= 6; ++n) {
      Z total = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        final long exact = brute(n, k, Angle.ANY, false)
          - 2 * brute(n - 1, k, Angle.ANY, false) + brute(n - 2, k, Angle.ANY, false)
          - 2 * (brute(n, k - 1, Angle.ANY, false)
          - 2 * brute(n - 1, k - 1, Angle.ANY, false) + brute(n - 2, k - 1, Angle.ANY, false))
          + brute(n, k - 2, Angle.ANY, false)
          - 2 * brute(n - 1, k - 2, Angle.ANY, false) + brute(n - 2, k - 2, Angle.ANY, false);
        assertEquals(Z.valueOf(exact), boxes.count(n, k));
        total = total.add(exact);
      }
      assertEquals(total, squares.boundingRowSum(n));
    }
  }

  public void testCongruences() {
    for (final Angle angle : Angle.values()) {
      for (int n = 1; n <= 7; ++n) {
        assertEquals(Z.valueOf(brute(n, n, angle, true)), GridIsoscelesTriangles.congruences(n, angle));
      }
    }
  }

  public void testSquareGrowth() {
    final A187452 right = new A187452();
    final GridIsoscelesTriangles.Squares squares = new GridIsoscelesTriangles.Squares(Angle.RIGHT);
    final GridIsoscelesTriangles.Squares jump = new GridIsoscelesTriangles.Squares(Angle.RIGHT);
    jump.count(160);
    for (int n = 1; n <= 160; ++n) {
      final Z expected = right.next();
      assertEquals(expected, squares.count(n));
      assertEquals(expected, jump.count(n));
    }
  }
}
