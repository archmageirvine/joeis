package irvine.oeis.a361;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361459 Number of partitions p of n such that 5*min(p) is a part of p.
 * @author Gregory Morse
 */
public class A361459 extends Sequence1 {

  private int mN = 0;
  private Z[] mCounts = new Z[1];

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN + 16;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] p = mCounts.clone();
      p[0] = Z.ONE;
      // Remove one copy each of the smallest part and its quintuple.
      for (int k = size - 1; k > 0; --k) {
        for (int j = k; j < size; ++j) {
          p[j] = p[j].add(p[j - k]);
        }
        for (int j = 6 * k; j < size; ++j) {
          mCounts[j] = mCounts[j].add(p[j - 6 * k]);
        }
      }
    }
    return mCounts[mN];
  }
}
