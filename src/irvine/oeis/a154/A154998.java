package irvine.oeis.a154;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A154998 Primes p such that p^2 divides A048861((p-1)/2).
 * @author Georg Fischer
 */
public class A154998 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      // Euler's criterion requires -2 to be a quadratic residue modulo p.
      if ((p & 7) == 1 || (p & 7) == 3) {
        final Z k = Z.valueOf(p / 2);
        if (k.modPow(k, Z.valueOf(p).square()).isOne()) {
          return Z.valueOf(p);
        }
      }
    }
  }
}
