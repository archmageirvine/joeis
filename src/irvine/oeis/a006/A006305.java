package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006305 Taylor series related to one in Ramanujan's Lost Notebook.
 * @author Sean A. Irvine
 */
public class A006305 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[] counts = new Z[n + 1];
    counts[0] = Z.ONE;
    // Start with 1/(1-x)^2 and accumulate the factors for each summand.
    for (int j = 1; j <= n; ++j) {
      counts[j] = Z.valueOf(j + 1);
    }
    Z sum = counts[n];
    for (int k = 1; k * (k + 1L) <= n; ++k) {
      for (int j = n; j >= 2 * k; --j) {
        counts[j] = counts[j].add(counts[j - 2 * k]);
      }
      for (int d = 2 * k; d <= 2 * k + 1; ++d) {
        for (int r = 0; r <= (d & 1); ++r) {
          for (int j = d; j <= n; ++j) {
            counts[j] = counts[j].add(counts[j - d]);
          }
        }
      }
      sum = sum.add(counts[n - k * (k + 1)]);
    }
    return sum;
  }
}
