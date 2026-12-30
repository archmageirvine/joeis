package irvine.oeis.a099;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.a000.A000960;

/**
 * A099207 A variation on Flavius's sieve (A000960): Start with the primes; at the k-th sieving step, remove every (k+1)-st term of the sequence remaining after the (k-1)-st sieving step; iterate.
 * @author Gregory Morse
 */
public class A099207 extends A000960 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mIndex = 0;

  @Override
  public Z next() {
    final long target = super.next().longValueExact();
    while (++mIndex < target) {
      mPrimes.nextPrime();
    }
    return Z.valueOf(mPrimes.nextPrime());
  }
}
