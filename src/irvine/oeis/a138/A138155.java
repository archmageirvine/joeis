package irvine.oeis.a138;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A138155 Triangle read by rows: T(n,k) is the number of Dyck paths with nondecreasing peaks having semilength n and with height of last peak equal to k (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A138155 extends LambdaTable {

  private final List<Z[]> mSums = new ArrayList<>();

  // Append a final peak of height k after a peak of height j at most k.
  private Z count(final int n, final int k) {
    while (mSums.size() < n) {
      final int r = mSums.size() + 1;
      final Z[] sums = new Z[r + 1];
      sums[0] = Z.ZERO;
      for (int h = 1; h <= r; ++h) {
        Z sum = h == r ? Z.ONE : Z.ZERO;
        for (int d = 1; d <= h && d < r; ++d) {
          final Z[] prev = mSums.get(r - d - 1);
          sum = sum.add(prev[Math.min(h, r - d)]).subtract(prev[h - d]);
        }
        sums[h] = sums[h - 1].add(sum);
      }
      mSums.add(sums);
    }
    final Z[] row = mSums.get(n - 1);
    return row[k].subtract(row[k - 1]);
  }

  /** Construct the sequence. */
  public A138155() {
    super(1, 1, n -> new Integer[] {1, n}, null);
    mLambda = this::count;
  }
}
