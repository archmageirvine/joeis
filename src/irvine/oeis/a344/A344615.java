package irvine.oeis.a344;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A344615 Number of compositions of n with no adjacent triples (..., x, y, z, ...) where x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A344615 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();
  private Z[] mDen = new Z[0];

  private void build(final int limit) {
    // Jovovic's denominator: sum of B(3j) - B(3j+1), with B(k)
    // the generating function for partitions into exactly k parts.
    final Z[] ways = new Z[limit + 1];
    Arrays.fill(ways, Z.ZERO);
    ways[0] = Z.ONE;
    mDen = ways.clone();
    for (int k = 1; k <= limit; ++k) {
      for (int n = k; n <= limit - k; ++n) {
        ways[n] = ways[n].add(ways[n - k]);
      }
      if (k % 3 != 2) {
        for (int n = k; n <= limit; ++n) {
          mDen[n] = k % 3 == 0 ? mDen[n].add(ways[n - k]) : mDen[n].subtract(ways[n - k]);
        }
      }
    }
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    if (n == mDen.length) {
      build(n + n / 2);
    }
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.subtract(mDen[k].multiply(mCounts.get(n - k)));
    }
    mCounts.add(sum);
    return sum;
  }
}
