package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006450;
import irvine.oeis.a007.A007504;

/**
 * A260981 Primes p that are equal to the sum of the first k primes where p=prime(prime(k)).
 * @author Georg Fischer
 */
public class A260981 extends Sequence1 {

  private final A006450 mPrimePrimes = new A006450();
  private final Sequence mSums = new A007504().skip(1);
  private int mK = 0;

  @Override
  public Z next() {
    // By the Rosser-Schoenfeld bound p(k) < 2k log k for k >= 6,
    // p(p(k)) < 8k log^2 k < k^2/2 < sum of the first k primes for k >= 1024.
    while (mK < 1023) {
      ++mK;
      final Z sum = mSums.next();
      if (sum.equals(mPrimePrimes.next())) {
        return sum;
      }
    }
    return null;
  }
}
