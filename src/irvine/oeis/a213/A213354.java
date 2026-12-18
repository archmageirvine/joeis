package irvine.oeis.a213;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A213354 Primes p with digit sums s(p) and s(s(p)) also prime, but s(s(s(p))) not prime.
 * @author Georg Fischer
 */
public class A213354 extends Sequence1 {

  private final Fast mPrime = new Fast();
  // The least possible digit sum is 67; the smallest integer with this sum is 49999999.
  private long mP = 49999998;

  @Override
  public Z next() {
    while (true) {
      mP = mPrime.nextPrime(mP);
      final long s = Functions.DIGIT_SUM.l(mP);
      final long t = Functions.DIGIT_SUM.l(s);
      if (mPrime.isPrime(s) && mPrime.isPrime(t) && !mPrime.isPrime(Functions.DIGIT_SUM.l(t))) {
        return Z.valueOf(mP);
      }
    }
  }
}
