package irvine.oeis.a403;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403991 Number of integer partitions of n in which each part exceeds its multiplicity by the same positive integer.
 * @author Gregory Morse
 */
public class A403991 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] p = new Z[size];
      for (int d = 1; d + 1 < size; ++d) {
        Arrays.fill(p, Z.ZERO);
        p[0] = Z.ONE;
        // A part occurring k times must be k + d.
        for (long k = 1; k * (k + d) < size; ++k) {
          final int w = (int) (k * (k + d));
          for (int i = size - 1; i >= w; --i) {
            p[i] = p[i].add(p[i - w]);
          }
        }
        for (int i = 1; i < size; ++i) {
          mCounts[i] = mCounts[i].add(p[i]);
        }
      }
    }
    return mCounts[mN];
  }
}
