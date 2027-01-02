package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403810 allocated for Atul Sharma.
 * @author Sean A. Irvine
 */
public class A403810 extends Sequence1 {

  private int mN = 0;
  private long[] mRow;
  private int mPos;

  private void computeRow(final int n) {
    final int m = n * (n - 1) / 2;

    // Maximum possible number of violations.
    final long a = n / 2;
    final long b = (n + 1) / 2;
    //final int kMax = (int) (a * b * (n - 2) / 2);
    final int kMax = (int) (a * b * (n - 2) / 2);

    mRow = new long[kMax + 1];
    mPos = 0;

    // Assign an index to every edge.
    final int[][] edgeIndex = new int[n][n];
    final int[] eu = new int[m];
    final int[] ev = new int[m];

    int e = 0;
    for (int u = 0; u < n; ++u) {
      for (int v = u + 1; v < n; ++v) {
        edgeIndex[u][v] = e;
        edgeIndex[v][u] = e;
        eu[e] = u;
        ev[e] = v;
        ++e;
      }
    }

    // For each edge, store the pairs of other edges
    // belonging to triples containing that edge.
    final int[][] pairs = new int[m][2 * Math.max(0, n - 2)];

    for (e = 0; e < m; ++e) {
      final int u = eu[e];
      final int v = ev[e];
      int p = 0;

      for (int w = 0; w < n; ++w) {
        if (w != u && w != v) {
          pairs[e][p++] = edgeIndex[u][w];
          pairs[e][p++] = edgeIndex[v][w];
        }
      }
    }

    // Enumerate all graphs in Gray-code order.
    final long total = 1L << m;
    long gray = 0;
    int violations = 0;

    ++mRow[0];

    for (long step = 1; step < total; ++step) {
      gray = step ^ (step >>> 1);

      // The single edge changed from the previous graph.
      final int changed = Long.numberOfTrailingZeros(step);
      final boolean on = (gray & (1L << changed)) != 0;
      final int[] pp = pairs[changed];

      for (int j = 0; j < pp.length; j += 2) {
        final boolean x = (gray & (1L << pp[j])) != 0;
        final boolean y = (gray & (1L << pp[j + 1])) != 0;

        final int oldCount = (on ? 0 : 1) + (x ? 1 : 0) + (y ? 1 : 0);
        final int newCount = (on ? 1 : 0) + (x ? 1 : 0) + (y ? 1 : 0);

        if (oldCount == 2) {
          --violations;
        }
        if (newCount == 2) {
          ++violations;
        }
      }

      ++mRow[violations];
    }
  }

  @Override
  public Z next() {
    if (mRow == null || mPos >= mRow.length) {
      computeRow(++mN);
    }
    return Z.valueOf(mRow[mPos++]);
  }
}
