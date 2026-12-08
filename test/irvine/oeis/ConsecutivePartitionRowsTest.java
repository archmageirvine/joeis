package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Literal enumeration of consecutive partitions and individual Dyck-path edges.
 * @author Gregory Morse
 */
public class ConsecutivePartitionRowsTest extends TestCase {

  private static int partitions(final int n, final int k) {
    int total = 0;
    for (int first = 1; first <= n; ++first) {
      int partial = 0;
      for (int i = 0; i < k; ++i) {
        partial += first + i;
      }
      if (partial <= n) {
        ++total;
      }
    }
    return total;
  }

  public void testColumns() {
    final ConsecutivePartitionRows squares = new ConsecutivePartitionRows(ConsecutivePartitionRows.Mode.COLUMN_SQUARE_SUM);
    final ConsecutivePartitionRows gaps = new ConsecutivePartitionRows(ConsecutivePartitionRows.Mode.COLUMN_GAP_SUM);
    for (int n = 1; n <= 35; ++n) {
      for (int k = 1; partitions(n, k) > 0; ++k) {
        assertEquals(Z.valueOf(partitions(n, k)), ConsecutivePartitionRows.count(Z.valueOf(n), Z.valueOf(k)));
        int ss = 0;
        int sg = 0;
        for (int i = 1; i <= n; ++i) {
          final int count = partitions(i, k);
          ss += count * count;
          sg += count - partitions(i, k + 1);
        }
        assertEquals(Z.valueOf(ss), squares.next());
        assertEquals(Z.valueOf(sg), gaps.next());
      }
    }
  }

  public void testPathGeometry() {
    final ConsecutivePartitionRows bars = new ConsecutivePartitionRows(ConsecutivePartitionRows.Mode.VERTICAL_BARS);
    final ConsecutivePartitionRows edges = new ConsecutivePartitionRows(ConsecutivePartitionRows.Mode.ANTIDIAGONAL_EDGES);
    for (int n = 1; n <= 40; ++n) {
      int w = 0;
      while (partitions(n, w + 1) > 0) {
        ++w;
      }
      int x = n;
      int y = 0;
      int max = 0;
      final int[] histogram = new int[n + 1];
      for (int m = 1; m <= 2 * w; ++m) {
        final int k = Math.min(m, 2 * w + 1 - m);
        final int steps = partitions(n, k) - partitions(n, k + 1);
        for (int i = 0; i < steps; ++i) {
          if ((m & 1) != 0) {
            assertEquals(Z.valueOf(x), bars.next());
            ++y;
            ++histogram[x + y - n];
            max = Math.max(max, x + y - n);
          } else {
            ++histogram[x + y - n];
            --x;
          }
        }
      }
      assertEquals(0, x);
      assertEquals(n, y);
      for (int k = 1; k <= max; ++k) {
        assertEquals(Z.valueOf(histogram[k] / 2), edges.next());
      }
    }
  }
}
