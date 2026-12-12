package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.OrderedNeighborArray.Rule;
import junit.framework.TestCase;

/**
 * Check the frontier counts against direct grid enumeration.
 * @author Gregory Morse
 */
public class OrderedNeighborArrayTest extends TestCase {

  private long brute(final int[] a, final int pos, final int width, final int max, final int[][] directions, final int need) {
    if (pos == a.length) {
      for (int i = 0; i < a.length; ++i) {
        if (a[i] > 0) {
          int count = 0;
          for (final int[] step : directions) {
            final int r = i / width + step[0];
            final int c = i % width + step[1];
            if (r >= 0 && r < a.length / width && c >= 0 && c < width && a[r * width + c] >= a[i]) {
              ++count;
            }
          }
          if (count < need) {
            return 0;
          }
        }
      }
      return 1;
    }
    long count = 0;
    for (int x = 0; x <= max; ++x) {
      a[pos] = x;
      count += brute(a, pos + 1, width, max, directions, need);
    }
    return count;
  }

  public void testRectangles() {
    final int[][] orthogonal = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};
    final int[][] directed = {{-1, -1}, {0, 1}, {1, 0}};
    for (final Rule rule : Rule.values()) {
      final int[][] directions = rule == Rule.NW_E_S ? directed : orthogonal;
      final int need = rule == Rule.TWO_ORTHOGONAL ? 2 : 1;
      for (int q = 1; q <= 3; ++q) {
        final OrderedNeighborArray seq = new OrderedNeighborArray(q, rule);
        for (int r = 1; r <= 4; ++r) {
          for (int c = 1; c <= 3; ++c) {
            if (r * c <= 9) {
              final long wanted = brute(new int[r * c], 0, c, q, directions, need);
              assertEquals(Z.valueOf(wanted), seq.matrixElement(r, c));
              assertEquals(Z.valueOf(wanted), seq.matrixElement(c, r));
            }
          }
        }
      }
    }
  }
}
