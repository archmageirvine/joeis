package irvine.oeis.a378;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378479 Numbers k such that in base 2 the k-th composite is a substring of the k-th prime.
 * @author Gregory Morse
 */
public class A378479 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final SegmentedPrimeIterator mSkip = new SegmentedPrimeIterator();
  private long mPrime = mSkip.nextPrime();
  private long mComposite = 1;
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      while (++mComposite == mPrime) {
        mPrime = mSkip.nextPrime();
      }
      if (Long.toBinaryString(mPrimes.nextPrime()).contains(Long.toBinaryString(mComposite))) {
        return Z.valueOf(mN);
      }
    }
  }
}
