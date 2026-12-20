package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007546 Number of steps to compute n-th prime in PRIMEGAME (fast version).
 * @author Sean A. Irvine
 */
public class A007546 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 1;
  private Z mSum = Z.ZERO;

  private Z f(final long n) {
    final Z[] divisors = Jaguar.factor(n).divisorsSorted();
    final long b = divisors[divisors.length - 2].longValue();
    Z sum = Z.ZERO;
    for (long d = b; d < n; ++d) {
      sum = sum.add(n / d);
    }
    sum = sum.multiply2();
    return sum.add(n - 1).add(Z.valueOf(n - b).multiply(Z.valueOf(n).multiply(6).add(2)));
  }

  @Override
  public Z next() {
    final long p = mPrime.nextPrime(mP);
    while (mP < p) {
      mSum = mSum.add(f(++mP));
    }
    return mSum;
  }
}
