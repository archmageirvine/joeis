package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a103.A103881;
import irvine.oeis.a103.A103884;
import irvine.oeis.a329.A329508;
import junit.framework.TestCase;

/**
 * Check the coordination counters against direct enumeration and graph distances.
 * @author Gregory Morse
 */
public class LatticeCoordinationTest extends TestCase {

  private long roots(final int n, final int sum, final int norm, final boolean balanced) {
    if (n == 0) {
      return norm == 0 && (!balanced || sum == 0) ? 1 : 0;
    }
    long count = 0;
    for (int x = -norm; x <= norm; ++x) {
      count += roots(n - 1, sum + x, norm - Math.abs(x), balanced);
    }
    return count;
  }

  public void testRootShells() {
    final RootLatticeCoordination a = new A103881();
    final RootLatticeCoordination c = new A103884();
    for (int n = 2; n <= 4; ++n) {
      for (int k = 0; k <= 3; ++k) {
        assertEquals(Z.valueOf(roots(n + 1, 0, 2 * k, true)), a.matrixElement(n, k));
        assertEquals(Z.valueOf(roots(n, 0, 2 * k, false)), c.matrixElement(n, k));
      }
    }
  }

  private long[] bfs(final int n, final boolean triangle) {
    final int[][] edges = triangle
      ? new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, -1}, {-1, 1}}
      : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    final long[] counts = new long[triangle ? n : 2 * (n / 2) + 1];
    final int[] distance = new int[n * n];
    Arrays.fill(distance, -1);
    distance[0] = 0;
    final ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.add(0);
    while (!queue.isEmpty()) {
      final int u = queue.removeFirst();
      ++counts[distance[u]];
      for (final int[] edge : edges) {
        final int x = Math.floorMod(u / n + edge[0], n);
        final int y = Math.floorMod(u % n + edge[1], n);
        final int v = x * n + y;
        if (distance[v] < 0) {
          distance[v] = distance[u] + 1;
          queue.addLast(v);
        }
      }
    }
    return counts;
  }

  public void testTorusDistances() {
    for (int n = 1; n <= 10; ++n) {
      assertTrue(Arrays.equals(bfs(n, false), CoordinationTorus.square(n)));
      assertTrue(Arrays.equals(bfs(n, true), CoordinationTorus.triangular(n)));
    }
  }

  public void testHoneycombAgainstProvedGeneratingFunction() {
    final HoneycombCylinderCoordination honeycomb = new A329508();
    for (int c = 1; c <= 8; ++c) {
      for (int d = 0; d <= 2 * c + 6; ++d) {
        final long coefficient = c == 1 ? (d == 0 ? 1 : 2)
          : 1 + (d >= 1 ? 2 : 0) + 3L * Math.max(0, Math.min(d, c - 1) - 1)
          + (d >= c ? 2 : 0) - Math.max(0, Math.min(d, 2 * c) - c - 1);
        assertEquals(Z.valueOf(coefficient), honeycomb.matrixElement(c, d));
      }
    }
  }
}
