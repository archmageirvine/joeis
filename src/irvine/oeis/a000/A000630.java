package irvine.oeis.a000;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A000630 Number of ways to represent n using the binary operator a * b = 2^a + b.
 * @author Sean A. Irvine
 */
public class A000630 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    Z count = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 0; (1L << k) <= n; ++k) {
      count = count.add(mCounts.get(k).multiply(mCounts.get(n - (1 << k))));
    }
    mCounts.add(count);
    return count;
  }
}
