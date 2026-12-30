package irvine.oeis.a352;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A352523 Number of integer compositions of n with exactly k nonfixed points (parts not on the diagonal).
 * @author Gregory Morse
 */
public class A352523 extends BaseTriangle {

  // Prefix sums by total, length and number of nonfixed parts.
  private final List<Z[][]> mPrefix = new ArrayList<>();
  private Z[] mCounts;

  private Z prefix(final int n, final int len, final int k) {
    return n < len || k < 0 || k > len ? Z.ZERO : mPrefix.get(n)[len][k];
  }

  private Z exact(final int n, final int len, final int k) {
    return prefix(n, len, k).subtract(prefix(n - 1, len, k));
  }

  private void extend(final int n) {
    final Z[][] row = new Z[n + 1][];
    row[0] = new Z[] {Z.ONE};
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, n == 0 ? Z.ONE : Z.ZERO);
    for (int j = 1; j <= n; ++j) {
      row[j] = new Z[j + 1];
      for (int k = 0; k <= j; ++k) {
        // Treat every last part as nonfixed, then correct the case of part j.
        final Z t = prefix(n - 1, j - 1, k - 1).subtract(exact(n - j, j - 1, k - 1)).add(exact(n - j, j - 1, k));
        row[j][k] = prefix(n - 1, j, k).add(t);
        mCounts[k] = mCounts[k].add(t);
      }
    }
    mPrefix.add(row);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      extend(n);
    }
    return mCounts[k];
  }
}
