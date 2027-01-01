package irvine.oeis.a342;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A342528 Number of compositions with alternating parts weakly decreasing (or weakly increasing).
 * @author Gregory Morse
 */
public class A342528 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private void build(final int limit) {
    // Odd and even positions are partitions of equal lengths or lengths differing by one.
    final Z[] ways = new Z[limit + 1];
    Arrays.fill(ways, Z.ZERO);
    ways[0] = Z.ONE;
    mCounts = ways.clone();
    for (int k = 1; 2 * k - 1 <= limit; ++k) {
      for (int j = 2 * k - 1; j <= 2 * k; ++j) {
        for (int n = k; n <= limit - j; ++n) {
          ways[n] = ways[n].add(ways[n - k]);
        }
        for (int n = j; n <= limit; ++n) {
          mCounts[n] = mCounts[n].add(ways[n - j]);
        }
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
