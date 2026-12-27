package irvine.oeis.a177;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A177739 In those partitions of n with every part &gt;=3, the total number of parts (counted with multiplicity).
 * @author Gregory Morse
 */
public class A177739 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ZERO};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] p = new Z[size];
      Arrays.fill(p, Z.ZERO);
      p[0] = Z.ONE;
      for (int k = 3; k < size; ++k) {
        for (int i = k; i < size; ++i) {
          mCounts[i] = mCounts[i].add(mCounts[i - k]).add(p[i - k]);
          p[i] = p[i].add(p[i - k]);
        }
      }
    }
    return mCounts[mN];
  }
}
