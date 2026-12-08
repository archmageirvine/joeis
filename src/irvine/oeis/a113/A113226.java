package irvine.oeis.a113;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A113226 Number of permutations of [n] avoiding the pattern 12-34.
 * @author Gregory Morse
 */
public class A113226 extends Sequence0 {

  private Z[][] mCounts;

  @Override
  public Z next() {
    if (mCounts == null) {
      mCounts = new Z[0][];
      return Z.ONE;
    }
    if (mCounts.length == 0) {
      mCounts = new Z[][] {null, {Z.ZERO, Z.ZERO}, {Z.ZERO, Z.ONE}};
      return Z.ONE;
    }
    final int n = mCounts.length - 2;
    final Z[][] next = new Z[n + 3][n + 2];
    final Z[] delta = new Z[n + 3];
    Arrays.fill(delta, Z.ZERO);
    // Bevan, Cheon, and Kitaev, Proposition 11, grouped by the
    // lowest ascent top (row) and the final rank (column).
    Z total = Z.ZERO;
    for (int k = 1; k <= n + 1; ++k) {
      final Z[] row = mCounts[k];
      Z below = Z.ZERO;
      for (int j = 1; j < k; ++j) {
        below = below.add(row[j]);
        delta[j + 1] = delta[j + 1].add(row[j]);
      }
      delta[k + 1] = delta[k + 1].subtract(below);
      final Z prefix = k <= n ? below.add(row[k]) : below;
      Z suffix = Z.ZERO;
      for (int j = n + 1; j > 0; --j) {
        if (j <= n) {
          suffix = suffix.add(row[j]);
        }
        if (j <= k) {
          next[k + 1][j] = suffix;
          total = total.add(suffix);
        } else {
          final Z count = prefix.add(suffix);
          next[k][j] = count;
          total = total.add(count);
        }
      }
    }
    Z diagonal = Z.ZERO;
    for (int k = 1; k <= n + 1; ++k) {
      diagonal = diagonal.add(delta[k]);
      next[k][k] = diagonal;
      total = total.add(diagonal);
    }
    mCounts = next;
    return total;
  }
}
