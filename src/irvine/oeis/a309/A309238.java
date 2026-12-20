package irvine.oeis.a309;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A309238 Non-prime-square numbers equal to the sum of squares of consecutive primes from the least prime factor to the largest prime factor.
 * @author Georg Fischer
 */
public class A309238 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private long mQ = 2;

  @Override
  public Z next() {
    // All sums ending at a later prime exceed q^2.
    while (mPending.isEmpty() || Z.valueOf(mQ).square().compareTo(mPending.first()) < 0) {
      mQ = mPrime.nextPrime(mQ);
      Z sum = Z.valueOf(mQ).square();
      for (long p = mPrime.prevPrime(mQ); p >= 2; p = mPrime.prevPrime(p)) {
        sum = sum.add(Z.valueOf(p).square());
        if (sum.mod(mQ) == 0 && sum.mod(p) == 0 && Functions.LPF.l(sum) == p && Functions.GPF.l(sum) == mQ) {
          mPending.add(sum);
        }
      }
    }
    return mPending.pollFirst();
  }
}
