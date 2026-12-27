package irvine.oeis.a401;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a028.A028871;

/**
 * A401413 Indices k such that prime(k) + 2 is a square.
 * @author Gregory Morse
 */
public class A401413 extends Sequence1 {

  private final Sequence mTargets = new A028871();
  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mP = mPrimes.nextPrime();
  private long mCount = 0;

  @Override
  public Z next() {
    final long target = mTargets.next().longValueExact();
    while (mP <= target) {
      ++mCount;
      mP = mPrimes.nextPrime();
    }
    return Z.valueOf(mCount);
  }
}
