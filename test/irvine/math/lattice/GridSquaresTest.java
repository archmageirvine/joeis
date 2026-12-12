package irvine.math.lattice;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent checks of square-grid counts and both growth paths.
 * @author Gregory Morse
 */
public class GridSquaresTest extends TestCase {

  private static Z fromBoxes(final int n, final boolean acute) {
    Z total = Z.ZERO;
    for (int r = 1; r < n; ++r) {
      for (int s = 1; s <= r; ++s) {
        final Z boxes = acute ? GridTriangleBoxes.acute(r + 1, s + 1) : GridTriangleBoxes.obtuse(r + 1, s + 1);
        total = total.add(boxes.multiply(n - r).multiply(n - s).multiply(r == s ? 1 : 2));
      }
    }
    return total;
  }

  public void testAngleGrowth() {
    for (final boolean acute : new boolean[] {false, true}) {
      final GridTriangleAngles batched = new GridTriangleAngles(acute);
      final GridTriangleAngles mixed = new GridTriangleAngles(acute, 9);
      final GridTriangleAngles direct = new GridTriangleAngles(acute, 0);
      final GridTriangleAngles jump = new GridTriangleAngles(acute);
      jump.count(37);
      for (int n = 1; n <= 37; ++n) {
        final Z expected = fromBoxes(n, acute);
        assertEquals(expected, batched.count(n));
        assertEquals(expected, mixed.count(n));
        assertEquals(expected, direct.count(n));
        assertEquals(expected, jump.count(n));
      }
    }
  }

  private static long diagonalRectangles(final int n) {
    long corners = 0;
    for (int a = 0; a < n * n; ++a) {
      for (int b = 0; b < n * n; ++b) {
        final int x = b / n - a / n;
        final int y = b % n - a % n;
        if (x != 0 && y != 0) {
          for (int c = b + 1; c < n * n; ++c) {
            final int u = c / n - a / n;
            final int v = c % n - a % n;
            final int r = a / n + x + u;
            final int s = a % n + y + v;
            if (c != a && x * u + y * v == 0 && r >= 0 && r < n && s >= 0 && s < n) {
              ++corners;
            }
          }
        }
      }
    }
    assertEquals(0, corners % 4);
    return corners / 4;
  }

  public void testDiagonalRectangles() {
    final GridDiagonalRectangles count = new GridDiagonalRectangles();
    final GridDiagonalRectangles jump = new GridDiagonalRectangles();
    jump.count(71);
    for (int n = 1; n <= 10; ++n) {
      final Z expected = Z.valueOf(diagonalRectangles(n));
      assertEquals(expected, count.count(n));
      assertEquals(expected, jump.count(n));
    }
  }
}
