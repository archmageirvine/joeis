package irvine.oeis.a009;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A009490 Number of distinct orders of permutations of n objects; number of nonisomorphic cyclic subgroups of symmetric group S_n.
 * @author Sean A. Irvine
 */
public class A009490 extends Sequence0 {

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private void compute(final int n) {
    final Fast prime = new Fast();
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, Z.ONE);
    // For each prime choose at most one positive power as a cycle length.
    for (long p = 2; p <= n; p = prime.nextPrime(p)) {
      for (int j = n; j >= p; --j) {
        for (long q = p; q <= j; q *= p) {
          mCounts[j] = mCounts[j].add(mCounts[j - (int) q]);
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
