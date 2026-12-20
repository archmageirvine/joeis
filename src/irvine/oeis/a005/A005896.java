package irvine.oeis.a005;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005896 Weighted count of partitions with odd parts.
 * @author Sean A. Irvine
 */
public class A005896 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; k += 2) {
      final Z before = counts[n];
      for (int j = k; j <= n; ++j) {
        counts[j] = counts[j].add(counts[j - k]);
      }
      // Partitions whose largest part is k have weight (k-1)/2.
      sum = sum.add(counts[n].subtract(before).multiply(k / 2));
    }
    return sum;
  }
}
