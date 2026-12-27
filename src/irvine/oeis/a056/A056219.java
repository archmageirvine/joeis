package irvine.oeis.a056;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A056219 Number of partitions of n in SPM(n): these are the partitions obtained from (n) by iteration of the following transformation: p -&gt; p' if p' is a partition (i.e., decreasing) and p' is obtained from p by removing a unit from the i-th component of p and adding one to the (i+1)-th component, for any i.
 * @author Sean A. Irvine
 */
public class A056219 extends Sequence1 {

  private int mN = 0;
  private Z[] mCounts = new Z[0];

  private void compute(final int n) {
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, Z.ZERO);
    Z[] prod = new Z[n + 1];
    Arrays.fill(prod, Z.ZERO);
    prod[0] = Z.ONE;
    for (int j = 1; (long) j * (j + 1) / 2 <= n; ++j) {
      final int shift = j * (j + 1) / 2;
      // Multiply by 1/(1-x^j) + x.
      final Z[] next = Arrays.copyOf(prod, n - shift + 1);
      for (int k = j; k < next.length; ++k) {
        next[k] = next[k].add(next[k - j]);
      }
      for (int k = 1; k < next.length; ++k) {
        next[k] = next[k].add(prod[k - 1]);
      }
      for (int k = 0; k < next.length; ++k) {
        mCounts[shift + k] = mCounts[shift + k].add(next[k]);
      }
      prod = next;
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(2 * mN);
    }
    return mCounts[mN];
  }
}
