package irvine.oeis.a382;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A382204 Number of normal multiset partitions of weight n into constant blocks with a common sum.
 * @author Gregory Morse
 */
public class A382204 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      // The common sum must be a multiple of lcm(1,...,m).
      long lcm = 1;
      for (int m = 1; lcm < size; ++m) {
        lcm = Functions.LCM.l(lcm, m);
        if (lcm >= size) {
          break;
        }
        final Z[] p = new Z[size];
        Arrays.fill(p, Z.ZERO);
        p[0] = Z.ONE;
        for (int j = 1; j <= m; ++j) {
          // At least one constant block of j's, each of length lcm / j.
          final int d = (int) (lcm / j);
          System.arraycopy(p, 0, p, d, size - d);
          Arrays.fill(p, 0, d, Z.ZERO);
          for (int k = d; k < size; ++k) {
            p[k] = p[k].add(p[k - d]);
          }
        }
        for (int k = 1; k < size; ++k) {
          for (int n = k; n < size; n += k) {
            mCounts[n] = mCounts[n].add(p[k]);
          }
        }
      }
    }
    return mCounts[mN];
  }
}
