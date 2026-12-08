package irvine.oeis.a376;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376201 Fixed points in A376198.
 * @author Gregory Morse
 */
public class A376201 extends Sequence1 {

  private static final Fast PRIME = new Fast();
  private long mN = 0;
  private long mEnd = 3;
  private long mFirstPrime = 4;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (mN < mFirstPrime) {
        // Every composite before the first missing prime keeps its place.
        return Z.valueOf(mN);
      }
      if (mN <= mEnd) {
        // Primes are deferred past the composites. Only a final prime
        // immediately before the next composite can keep its own place.
        mN = mEnd;
        if (PRIME.isPrime(mEnd)) {
          return Z.valueOf(mEnd);
        }
      }
      mN = mEnd;
      mFirstPrime = PRIME.nextPrime(mEnd);
      mEnd = PrimeCompositeRuns.regionEnd(mFirstPrime);
    }
  }
}
