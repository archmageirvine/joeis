package irvine.oeis.a369;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A369695 Number of ordered pairs (p,q) of partitions of n such that the set of parts in q is equal to the set of parts in p.
 * @author Gregory Morse
 */
public class A369695 extends Sequence0 {
  private Z[] mDiagonal = {Z.ONE};
  private int mN = -1;

  private static Z[] count(final int n) {
    final Z[][] f = new Z[n + 1][n + 1];
    final Z[][] horizontal = new Z[n + 1][n + 1];
    for (final Z[] row : f) {
      Arrays.fill(row, Z.ZERO);
    }
    f[0][0] = Z.ONE;
    for (int d = 1; d <= n; ++d) {
      // Include part d in neither partition, or in both with positive
      // multiplicities. Apply the two geometric sums without mixing layers.
      for (int i = d; i <= n; ++i) {
        for (int j = 0; j <= n - d; ++j) {
          horizontal[i][j] = i - d < d ? f[i - d][j] : f[i - d][j].add(horizontal[i - d][j]);
        }
      }
      for (int i = d; i <= n; ++i) {
        final Z[] vertical = new Z[d];
        Arrays.fill(vertical, Z.ZERO);
        for (int j = d; j <= n; ++j) {
          final int r = j % d;
          vertical[r] = vertical[r].add(horizontal[i][j - d]);
          f[i][j] = f[i][j].add(vertical[r]);
        }
      }
    }
    final Z[] result = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      result[k] = f[k][k];
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mN >= mDiagonal.length) {
      mDiagonal = count(mN + mN / 2 + 8);
    }
    return mDiagonal[mN];
  }
}
