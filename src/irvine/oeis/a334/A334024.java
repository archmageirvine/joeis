package irvine.oeis.a334;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A334024 Numbers k such that s(k) = s(k+1), where s(k) is the sum of unitary divisors of k that are larger than sqrt(k) (A334023).
 * @author Georg Fischer
 */
public class A334024 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 15;
  private final long[] mSums = new long[BLOCK_SIZE];
  private long mN = 0;
  private long mPrev = -1;

  private void sieve(final long start) {
    Arrays.fill(mSums, 0);
    final long end = Math.addExact(start, BLOCK_SIZE);
    // Each unitary factorization n = d * q, d < q, contributes q to A334023(n).
    for (long d = 1; d <= (end - 1) / d; ++d) {
      final long first = Math.max(d, (start - 1) / d) + 1;
      for (long q = first; q <= (end - 1) / d; ++q) {
        if (Functions.GCD.l(d, q) == 1) {
          final int k = (int) (d * q - start);
          mSums[k] = Math.addExact(mSums[k], q);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN % BLOCK_SIZE);
      if (k == 0) {
        sieve(mN + 1);
      }
      ++mN;
      if (mPrev == mSums[k]) {
        return Z.valueOf(mN - 1);
      }
      mPrev = mSums[k];
    }
  }
}
