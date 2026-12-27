package irvine.oeis.a053;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A053091 Number of F^3-convex polyominoes on the honeycomb lattice by number of cells.
 * @author Sean A. Irvine
 */
public class A053091 extends Sequence1 {

  // After Michael Somos

  private int mN = 0;
  private Z[] mCounts = new Z[0];

  private void compute(final int n) {
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, Z.ZERO);
    // Square the sum of x^(T(i-1)-T(k-1)), then multiply by x^i*(1+x^i)/(1-x^i).
    for (int i = 1; i <= n; ++i) {
      for (int k = i; k > 0; --k) {
        final long u = (long) (i - k) * (i + k - 1) / 2;
        if (2 * u + i > n) {
          break;
        }
        for (int j = k; j > 0; --j) {
          final long v = (long) (i - j) * (i + j - 1) / 2;
          if (u + v + i > n) {
            break;
          }
          final int first = (int) (u + v + i);
          final int mult = j == k ? 1 : 2;
          mCounts[first] = mCounts[first].add(mult);
          for (int t = first + i; t <= n; t += i) {
            mCounts[t] = mCounts[t].add(2L * mult);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(2 * mN);
    }
    return mCounts[mN];
  }
}
