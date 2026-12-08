package irvine.oeis.a376;

import irvine.factor.prime.Fast;
import irvine.factor.prime.PrimeCountSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Run boundaries of the least-missing-prime/composite permutation.
 * @author Gregory Morse
 */
class PrimeCompositeRuns extends Sequence1 {

  enum Mode {
    FIRST_INDEX, FIRST_PRIME, LAST_INDEX, LAST_PRIME, PRIMES, NONPRIMES, REGION
  }

  private static final Fast PRIME = new Fast();
  private final Mode mMode;
  private long mEnd = 0;
  private long mFirstPrime = 2;
  private long mPrimeCount = 0;

  PrimeCompositeRuns(final Mode mode) {
    mMode = mode;
  }

  static long regionEnd(final long first) {
    // The composite run consumes through twice the first missing prime.
    // The following prime run fills all gaps up to the next composite.
    final long twice = Math.multiplyExact(2, first);
    return PRIME.isPrime(twice + 1) ? twice + 1 : twice;
  }

  @Override
  public Z next() {
    final long first = mFirstPrime;
    final long previousEnd = mEnd;
    mEnd = previousEnd == 0 ? 3 : regionEnd(first);
    mFirstPrime = PRIME.nextPrime(mEnd);
    if (mMode == Mode.FIRST_PRIME) {
      return Z.valueOf(first);
    }
    if (mMode == Mode.LAST_PRIME) {
      return Z.valueOf(PRIME.prevPrime(Math.addExact(mEnd, 1)));
    }
    if (mMode == Mode.LAST_INDEX) {
      return Z.valueOf(mEnd);
    }
    final long region = mEnd - previousEnd;
    if (mMode == Mode.REGION) {
      return Z.valueOf(region);
    }
    final long count = PrimeCountSieve.count(mEnd);
    final long primeLength = count - mPrimeCount;
    mPrimeCount = count;
    switch (mMode) {
      case PRIMES:
        return Z.valueOf(primeLength);
      case NONPRIMES:
        return Z.valueOf(region - primeLength);
      default:
        return Z.valueOf(mEnd - primeLength + 1);
    }
  }
}
