package irvine.oeis.a141;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A141296 Primes p such that p-6^2, p-6, p, p+6 and p+6^2 are consecutive primes.
 * @author Gregory Morse
 */
public class A141296 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final long[] mWindow = new long[5];
  private int mHead = 0;

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      mWindow[mHead] = p;
      mHead = (mHead + 1) % mWindow.length;
      if (p - mWindow[mHead] == 72 && p - mWindow[(mHead + 1) % 5] == 42
        && p - mWindow[(mHead + 2) % 5] == 36 && p - mWindow[(mHead + 3) % 5] == 30) {
        return Z.valueOf(p - 36);
      }
    }
  }
}
