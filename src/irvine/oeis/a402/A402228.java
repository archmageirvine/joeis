package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402228 Smallest k &gt;= 1 for which the mean gap between prime(n) and its k prime successors is minimal.
 * @author Sean A. Irvine
 */
public class A402228 extends Sequence1 {

  // After Charles L. Hohn

  private int mN = 0;

  private double t(final int n, final int k, final Z p) {
    final double diff = Functions.PRIME.z(n + k).subtract(p).doubleValue();

    // Find the zero of d + k*log(d) + k - diff.
    double lo = 1.0;
    double hi = 1.0;

    while (hi + k * Math.log(hi) + k - diff < 0) {
      hi *= 2.0;
    }

    // If the derivative is already nonnegative at d=1,
    // the lower endpoint is the solution.
    if (hi > 1.0) {
      for (int j = 0; j < 100; ++j) {
        final double mid = (lo + hi) / 2.0;
        if (mid + k * Math.log(mid) + k - diff < 0) {
          lo = mid;
        } else {
          hi = mid;
        }
      }
    }

    final double d = hi;
    final double x = (diff + d * Math.log(d)) / (d + k);
    final double y = Math.log(n + k + d);

    return Math.max(x, y);
  }

  @Override
  public Z next() {
    final Z p = Functions.PRIME.z(++mN);
    double min = Double.POSITIVE_INFINITY;
    int bestK = 0;
    for (int k = 1; ; ++k) {
      final Z diff = Functions.PRIME.z(mN + k).subtract(p);
      final double mc = diff.doubleValue() / k;
      if (mc < min) {
        min = mc;
        bestK = k;
      }
      if (k % 100 == 0 && t(mN, k, p) > min) {
        break;
      }
    }
    return Z.valueOf(bestK);
  }
}
