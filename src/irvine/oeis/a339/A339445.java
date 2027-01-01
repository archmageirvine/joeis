package irvine.oeis.a339;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A339445 Number of partitions of n into squares such that the number of parts is a square.
 * @author Gregory Morse
 */
public class A339445 extends Sequence0 {

  private int mN = -1;
  private Z[][] mWays = new Z[0][];

  private void build(final int limit) {
    // Subtract 1 from every part. Positive remainders are at least 3.
    mWays = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      mWays[n] = new Z[n / 3 + 1];
      Arrays.fill(mWays[n], Z.ZERO);
    }
    mWays[0][0] = Z.ONE;
    for (int j = 2; j <= (limit + 1) / j; ++j) {
      final int p = j * j - 1;
      for (int n = p; n <= limit; ++n) {
        final Z[] prev = mWays[n - p];
        for (int k = 0; k < prev.length; ++k) {
          mWays[n][k + 1] = mWays[n][k + 1].add(prev[k]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mWays.length) {
      build(mN + mN / 3);
    }
    Z sum = Z.ZERO;
    for (int j = 0; (long) j * j <= mN; ++j) {
      final Z[] row = mWays[mN - j * j];
      for (int k = 0; k <= j * j && k < row.length; ++k) {
        sum = sum.add(row[k]);
      }
    }
    return sum;
  }
}
