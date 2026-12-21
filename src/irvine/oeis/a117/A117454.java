package irvine.oeis.a117;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A117454 Triangle read by rows: T(n,k) is the number of partitions of n into distinct parts such that the difference between the largest and smallest parts is k (n&gt;=1; 0&lt;=k&lt;=n-2 for n&gt;=2).
 * @author Gregory Morse
 */
public class A117454 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;
  private Z[] mRow = new Z[0];

  private Z[] row(final int n) {
    final Z[] counts = new Z[Math.max(1, n - 1)];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    // Fix the least part i. Before inserting j, count subsets of the intervening parts.
    for (int i = 1; 2 * i < n; ++i) {
      final Z[] ways = new Z[n - i + 1];
      Arrays.fill(ways, Z.ZERO);
      ways[0] = Z.ONE;
      for (int j = i + 1; j <= n - i; ++j) {
        counts[j - i] = counts[j - i].add(ways[n - i - j]);
        for (int k = n - i - j - 1; k >= j; --k) {
          ways[k] = ways[k].add(ways[k - j]);
        }
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(++mN);
      mK = 0;
    }
    return mRow[mK++];
  }
}
