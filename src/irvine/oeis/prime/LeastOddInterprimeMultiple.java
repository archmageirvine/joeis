package irvine.oeis.prime;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * First odd interprime divisible by each odd prime, or its prime-pair index.
 * @author Gregory Morse
 */
public class LeastOddInterprimeMultiple extends Sequence1 {

  private static final int[] SMALL_PRIMES = smallPrimes();
  private final Sequence mPrimes = new A000040();
  private final Fast mPrime = new Fast();
  private final Map<Z, Z> mFirst = new HashMap<>();
  private final boolean mIndex;
  private long mPair = 1;
  private Z mP = Z.TWO;
  private Z mLeft = Z.THREE;

  /**
   * Construct the sequence.
   * @param index true to return the index of the smaller prime in the pair
   */
  protected LeastOddInterprimeMultiple(final boolean index) {
    mIndex = index;
    mPrimes.next(); // Skip 2.
  }

  private static int[] smallPrimes() {
    final Fast prime = new Fast();
    return IntStream.iterate(3, p -> (int) prime.nextPrime(p)).takeWhile(p -> p <= 46340).toArray();
  }

  private void record(final Z prime, final Z value) {
    if (prime.compareTo(mP) >= 0) {
      mFirst.putIfAbsent(prime, value);
    }
  }

  private void recordFactors(final Z midpoint, final Z value) {
    if (midpoint.bitLength() > 31) {
      for (final Z p : Jaguar.factor(midpoint).toZArray()) {
        record(p, value);
      }
      return;
    }
    // Trial division with primitive arithmetic avoids allocating a
    // factorization object for each of the small odd midpoints.
    int n = midpoint.intValueExact();
    for (final int p : SMALL_PRIMES) {
      if (p * p > n) {
        break;
      }
      if (n % p == 0) {
        record(Z.valueOf(p), value);
        do {
          n /= p;
        } while (n % p == 0);
      }
    }
    if (n > 1) {
      record(Z.valueOf(n), value);
    }
  }

  @Override
  public Z next() {
    mP = mPrimes.next();
    while (!mFirst.containsKey(mP)) {
      final Z midpoint;
      if (mLeft.bitLength() <= 31) {
        final long left = mLeft.longValueExact();
        final long right = mPrime.nextPrime(left);
        midpoint = Z.valueOf((left + right) / 2);
        mLeft = Z.valueOf(right);
      } else {
        final Z right = mPrime.nextPrime(mLeft);
        midpoint = mLeft.add(right).divide2();
        mLeft = right;
      }
      ++mPair;
      if (midpoint.isOdd()) {
        final Z value = mIndex ? Z.valueOf(mPair) : midpoint;
        recordFactors(midpoint, value);
      }
    }
    return mFirst.remove(mP);
  }
}
