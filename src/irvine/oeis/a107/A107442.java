package irvine.oeis.a107;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A107442 Prime numbers p such that p+6 and p^2+6^2 are both primes.
 * @author Gregory Morse
 */
public class A107442 extends Sequence1 {

  private final SegmentedPrimeIterator mLower = new SegmentedPrimeIterator();
  private final SegmentedPrimeIterator mUpper = new SegmentedPrimeIterator();
  private long mQ = 0;

  @Override
  public Z next() {
    while (true) {
      final long p = mLower.nextPrime();
      while (mQ < p + 6) {
        mQ = mUpper.nextPrime();
      }
      if (mQ == p + 6 && Z.valueOf(p).square().add(36).isProbablePrime()) {
        return Z.valueOf(p);
      }
    }
  }
}
