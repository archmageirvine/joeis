package irvine.oeis.a348;

import irvine.factor.util.DivisorSumSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A348825 Numbers k such that the denominator of the harmonic mean of the divisors of k is larger than k.
 * @author Gregory Morse
 */
public class A348825 extends Sequence1 {
  private static final int BLOCK_SIZE = 1 << 14;
  private final DivisorSumSieve mSieve = new DivisorSumSieve(BLOCK_SIZE);
  private long mN = 0;
  private int mPosition = BLOCK_SIZE;

  static long denominator(final long n, final long tau, final long sigma) {
    // Cancel n first so that neither n*tau nor the total gcd can overflow.
    final long reduced = sigma / Functions.GCD.l(sigma, n);
    return reduced / Functions.GCD.l(reduced, tau);
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (mPosition == BLOCK_SIZE) {
        mSieve.sieve(mN);
        mPosition = 0;
      }
      final int k = mPosition++;
      final long sigma = mSieve.sigma(k);
      if (sigma > mN && denominator(mN, mSieve.tau(k), sigma) > mN) {
        return Z.valueOf(mN);
      }
    }
  }
}
