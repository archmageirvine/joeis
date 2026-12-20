package irvine.oeis.a062;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062881 Number of partitions of n^2 into exactly n nonzero parts, such that there are at most one 1's, two 2's, ... n-1 n-1's, n n's, n-1 n+1's, ... two 2n-2's and one 2n-1.
 * @author Sean A. Irvine
 */
public class A062881 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int n = ++mN;
    final int target = n * n;
    final Z[][] counts = new Z[n + 1][target + 1];
    for (final Z[] row : counts) {
      Arrays.fill(row, Z.ZERO);
    }
    counts[0][0] = Z.ONE;
    for (int k = 1; k < 2 * n; ++k) {
      final int limit = Math.min(k, 2 * n - k);
      for (int j = n; j > 0; --j) {
        for (int s = k; s <= Math.min(target, j * k); ++s) {
          for (int r = 1; r <= Math.min(j, limit) && r * k <= s; ++r) {
            counts[j][s] = counts[j][s].add(counts[j - r][s - r * k]);
          }
        }
      }
    }
    return counts[n][target];
  }
}
