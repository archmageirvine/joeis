package irvine.oeis.a256;

import java.util.function.LongPredicate;

import irvine.factor.prime.Fast;
import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256471 Numbers n for which there is an equal number of primes in range [prime(n)^2, prime(n)*prime(n+1)] as there are primes in range [prime(n)*prime(n+1), prime(n+1)^2].
 * @author Gregory Morse
 */
public class A256471 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final Fast mPrime = new Fast();
  private final LongPredicate mTest;
  private long mP = 2;
  private long mNext = 0;
  private long mN = 0;

  protected A256471(final LongPredicate test) {
    mTest = test;
  }

  /** Construct the sequence. */
  public A256471() {
    this(d -> d == 0);
  }

  // Successive intervals meet at prime squares. Stream the primes once
  // instead of storing the prime counting function through q^2.
  private long count(final long limit) {
    long count = 0;
    while (mNext < limit) {
      ++count;
      mNext = mPrimes.nextPrime();
    }
    return count;
  }

  @Override
  public Z next() {
    if (mN == 0) {
      mNext = mPrimes.nextPrime();
      count(mP * mP);
    }
    while (true) {
      final long q = mPrime.nextPrime(mP);
      final long lower = count(Math.multiplyExact(mP, q));
      final long upper = count(Math.multiplyExact(q, q));
      mP = q;
      ++mN;
      if (mTest.test(upper - lower)) {
        return Z.valueOf(mN);
      }
    }
  }
}
