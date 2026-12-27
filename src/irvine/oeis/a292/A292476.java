package irvine.oeis.a292;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A292476 Number of solutions to +-1 +- 3 +- 5 +- 7 +- ... +- (4*n-1) = 0.
 * @author Gregory Morse
 */
public class A292476 extends Sequence0 {

  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 0) {
      // The negative summands must have half the total weight, namely 2*n^2.
      final int size = 4 * mN * mN + 1;
      final int old = mCounts.length;
      mCounts = Arrays.copyOf(mCounts, size);
      Arrays.fill(mCounts, old, size, Z.ZERO);
      for (int j = 4 * mN - 3; j < 4 * mN; j += 2) {
        for (int k = size - 1; k >= j; --k) {
          mCounts[k] = mCounts[k].add(mCounts[k - j]);
        }
      }
    }
    return mCounts[mCounts.length / 2];
  }
}
