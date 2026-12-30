package irvine.oeis.a048;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * A048283 For k &gt;= a(n), there are A048284(n) numbers expressible as a sum of exactly k-n k-gonal numbers.
 * @author Gregory Morse
 */
public class A048283 extends A048284 {

  private final Map<Integer, int[]> mCounts = new HashMap<>();

  // Cauchy's lemma: four indices with triangular sum u can have any
  // odd sum b between sqrt(6u)+2 and sqrt(8u) (take a = 2u+b).
  // Add i indices equal to 3, 0 <= i <= j, then pad with ones.
  // For q >= bound, u=q-3i >= 144 makes these intervals overlap;
  // the test below guarantees overlap also between q and q+1.
  private int bound(final int length) {
    final int j = Math.min(length - 6, mN + 6);
    int q = 3 * j + 144;
    while ((int) Math.sqrt(8L * (q - 3 * j)) + 2 * j < (int) Math.sqrt(6L * (q + 1)) + mN + 9) {
      ++q;
    }
    return q;
  }

  private int count(final int k, final int length) {
    final int q = bound(length);
    final int limit = Math.addExact(Math.multiplyExact(k - 2, q), (int) Math.sqrt(6L * q) + 5);
    int[] counts = mCounts.get(k);
    if (counts == null || counts[0] < limit) {
      final int[] cost = new int[Math.addExact(limit, limit / 2)];
      for (int x = 1; x < cost.length; ++x) {
        cost[x] = x;
      }
      for (long j = 2; ; ++j) {
        final long coin = (k - 2) * j * (j - 1) / 2 + j;
        if (coin >= cost.length) {
          break;
        }
        for (int x = (int) coin; x < cost.length; ++x) {
          cost[x] = Math.min(cost[x], cost[x - (int) coin] + 1);
        }
      }
      counts = new int[k + 1];
      counts[0] = cost.length;
      for (final int c : cost) {
        if (c > 0 && c <= k) {
          ++counts[c];
        }
      }
      mCounts.put(k, counts);
    }
    return counts[length];
  }

  @Override
  public Z next() {
    final int stable = super.next().intValueExact();
    // Above this length all relevant triangular parts fit as copies
    // of k, so the stable criterion in A048284 applies. For k=5,
    // already 9, 21 and 31 require five pentagonal summands.
    int length = bound(mN + 12) + 3;
    while (length >= 6 && count(mN + length, length) == stable) {
      --length;
    }
    return Z.valueOf(mN + length + 1);
  }
}
