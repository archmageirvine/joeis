package irvine.oeis.a238;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A238794 Number T(n,k) of standard Young tableaux with n cells and k as last value in the first row; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A238794 extends Triangle {

  private void fill(final int n) {
    // Rank partitions lexicographically by counting partitions of s
    // whose largest part is at most r.
    final int[][] p = new int[n + 1][n + 1];
    Arrays.fill(p[0], 1);
    for (int s = 1; s <= n; ++s) {
      for (int r = 1; r <= n; ++r) {
        p[s][r] = Math.addExact(p[s][r - 1], r > s ? 0 : p[s - r][r]);
      }
    }
    Arrays.fill(mLastRow, Z.ZERO);
    Z[] ways = new Z[p[n][n]];
    Arrays.fill(ways, Z.ONE);
    final int[] suffix = new int[n + 1];
    // Transpose and remove cells in decreasing label order. The first
    // time we lose a row we have removed the desired entry.
    for (int s = n; s > 0; --s) {
      final Z[] next = new Z[p[s - 1][s - 1]];
      Arrays.fill(next, Z.ZERO);
      final IntegerPartition part = new IntegerPartition(s);
      int[] a;
      while ((a = part.next()) != null) {
        suffix[a.length] = 0;
        int sum = 0;
        for (int i = a.length - 1; i >= 0; --i) {
          sum += a[i];
          suffix[i] = suffix[i + 1] + p[sum][a[i] - 1];
        }
        final Z w = ways[suffix[0]];
        if (w.isZero()) {
          continue;
        }
        int prefix = 0;
        for (int i = 0; i < a.length; ++i) {
          if (i + 1 == a.length || a[i] > a[i + 1]) {
            if (a[i] == 1) {
              final Z f = IntegerPartition.numStandardYoungTableaux(Arrays.copyOf(a, i));
              mLastRow[s] = mLastRow[s].add(w.multiply(f));
            } else {
              // Removing a corner changes prefix sizes but not suffix ranks.
              final int rank = prefix + p[sum - 1][a[i] - 2] + suffix[i + 1];
              next[rank] = next[rank].add(w);
            }
          }
          prefix += p[sum - 1][a[i] - 1];
          sum -= a[i];
        }
      }
      ways = next;
    }
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      fill(n);
    }
    return mLastRow[k];
  }
}
