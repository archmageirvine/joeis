package irvine.oeis.a001;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A001524 Number of stacks, or arrangements of n pennies in contiguous rows, each touching 2 in row below.
 * @author Sean A. Irvine
 */
public class A001524 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k * (k + 1L) / 2 <= n; ++k) {
      // The factor for the top row occurs once, all smaller factors twice.
      for (int j = k; j <= n; ++j) {
        counts[j] = counts[j].add(counts[j - k]);
      }
      sum = sum.add(counts[n - k * (k + 1) / 2]);
      for (int j = k; j <= n; ++j) {
        counts[j] = counts[j].add(counts[j - k]);
      }
    }
    return sum;
  }
}
