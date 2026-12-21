package irvine.oeis.a374;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A374742 Number of integer compositions of n whose leaders of weakly decreasing runs are identical.
 * @author Gregory Morse
 */
public class A374742 extends Sequence0 {

  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  private void build(final int limit) {
    // Cut at every occurrence of the common leader m. Each block is m
    // followed by a partition into parts < m. Nonempty lists of blocks
    // have generating function x^m / (prod_{j<m}(1-x^j) - x^m).
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    final Z[] product = mCounts.clone();
    final Z[] series = new Z[limit];
    for (int m = 1; m <= limit; ++m) {
      series[0] = Z.ONE;
      mCounts[m] = mCounts[m].add(1);
      for (int k = 1; k <= limit - m; ++k) {
        Z c = k >= m ? series[k - m] : Z.ZERO;
        for (int i = 1; i <= k; ++i) {
          if (!product[i].isZero()) {
            c = c.subtract(product[i].multiply(series[k - i]));
          }
        }
        series[k] = c;
        mCounts[m + k] = mCounts[m + k].add(c);
      }
      for (int i = limit; i >= m; --i) {
        product[i] = product[i].subtract(product[i - m]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(2 * mN);
    }
    return mCounts[mN];
  }
}
