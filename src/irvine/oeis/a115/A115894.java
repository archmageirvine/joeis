package irvine.oeis.a115;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115894 Numbers k such that phi(k)*prime(k) is a palindrome.
 * @author Gregory Morse
 */
public class A115894 extends Sequence1 {

  private static final int BLOCK = 1 << 15;
  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int k = (int) (mN % BLOCK);
      ++mN;
      if (k == 0) {
        mPhi.sieve(mN, 1);
      }
      if (Predicates.PALINDROME.is(Z.valueOf(mPrimes.nextPrime()).multiply(mPhi.value(k)))) {
        return Z.valueOf(mN);
      }
    }
  }
}
