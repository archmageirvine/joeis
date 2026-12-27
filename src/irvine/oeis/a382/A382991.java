package irvine.oeis.a382;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A382991 Number of compositions of n such that any part 1 at position k can be k different colors.
 * @author Gregory Morse
 */
public class A382991 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN + 16;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      mCounts[0] = Z.ONE;
      final Z[] p = mCounts.clone();
      // After removing one from each part, position k contributes k + x/(1-x).
      for (int k = 1; k < size; ++k) {
        Z sum = Z.ZERO;
        for (int j = 0; j < size - k; ++j) {
          final Z prev = p[j];
          p[j] = prev.multiply(k).add(sum);
          sum = sum.add(prev);
          mCounts[k + j] = mCounts[k + j].add(p[j]);
        }
      }
    }
    return mCounts[mN];
  }
}
