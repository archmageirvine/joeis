package irvine.oeis.a260;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A260966 a(0)=1, then a(n) is the least sum of two successive primes that is a multiple of n and &gt; a(n-1).
 * @author Gregory Morse
 */
public class A260966 extends Sequence0 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mP = mPrimes.nextPrime();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    long t;
    do {
      final long q = mPrimes.nextPrime();
      t = mP + q;
      mP = q;
    } while (t % mN != 0);
    return Z.valueOf(t);
  }
}
