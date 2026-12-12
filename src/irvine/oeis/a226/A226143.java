package irvine.oeis.a226;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A226143 a(n) is the smallest k &gt; 0 such that A000793(n)^k &gt;= n!.
 * @author Gregory Morse
 */
public class A226143 extends Sequence1 {

  private Z[] mLandau = {Z.ONE};
  private Z mFactorial = Z.ONE;
  private int mN = 0;

  private void computeLandau(final int limit) {
    final Z[] best = new Z[limit + 1];
    Arrays.fill(best, Z.ONE);
    final Fast prime = new Fast();
    for (long p = 2; p <= limit; p = prime.nextPrime(p)) {
      // A maximal permutation order is a product of distinct prime powers,
      // with their sum at most n: split each cycle into coprime prime powers.
      // Descending budgets use at most one power of each prime.
      for (int n = limit; n >= p; --n) {
        for (long q = p; q <= n; q *= p) {
          best[n] = best[n].max(best[n - (int) q].multiply(q));
        }
      }
    }
    mLandau = best;
  }

  @Override
  public Z next() {
    mFactorial = mFactorial.multiply(++mN);
    if (mN >= mLandau.length) {
      computeLandau(Math.multiplyExact(2, mN));
    }
    final Z order = mLandau[mN];
    if (order.isOne()) {
      return Z.ONE;
    }
    int k = Math.max(1, mFactorial.bitLength() / order.bitLength());
    Z power = order.pow(k);
    while (power.compareTo(mFactorial) < 0) {
      power = power.multiply(order);
      ++k;
    }
    while (k > 1 && power.divide(order).compareTo(mFactorial) >= 0) {
      power = power.divide(order);
      --k;
    }
    return Z.valueOf(k);
  }
}
