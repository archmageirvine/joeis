package irvine.oeis.a355;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;
import irvine.oeis.a339.A339312;

/**
 * A355385 Number of pairs (y, v) of integer partitions of n where the length of v equals the number of distinct parts in y.
 * @author Gregory Morse
 */
public class A355385 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      final Z[][] p = A339312.counts(size, null);
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      for (int k = 1; k < p.length; ++k) {
        for (int n = k * (k + 1) / 2; n < size; ++n) {
          mCounts[n] = mCounts[n].add(p[k][n].multiply(mPartitions.a(n, k)));
        }
      }
    }
    return mCounts[mN];
  }
}
