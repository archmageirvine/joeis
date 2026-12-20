package irvine.oeis.a089;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A089895 Prime numbers p for which there exists an integer q &gt; p such that the sum of all primes &lt;= p equals the sum of all primes between p+1 and q.
 * @author Georg Fischer
 */
public class A089895 extends Sequence1 {

  private final SegmentedPrimeIterator mLeft = new SegmentedPrimeIterator();
  private final SegmentedPrimeIterator mRight = new SegmentedPrimeIterator();
  private long mDifference = 0;

  @Override
  public Z next() {
    // Merge the increasing sequences 2*S(p) and S(q), where S is the
    // prime summatory function. Only their small difference is needed.
    while (true) {
      final long p = mLeft.nextPrime();
      mDifference = Math.addExact(mDifference, Math.multiplyExact(2, p));
      while (mDifference > 0) {
        mDifference -= mRight.nextPrime();
      }
      if (mDifference == 0) {
        return Z.valueOf(p);
      }
    }
  }
}
