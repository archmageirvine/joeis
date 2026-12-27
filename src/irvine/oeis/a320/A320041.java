package irvine.oeis.a320;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.InverseTotientSums;
import irvine.oeis.Sequence1;

/**
 * A320041 Primes that are values of A215240.
 * @author Gregory Morse
 */
public class A320041 extends Sequence1 {

  private final InverseTotientSums mSums = new InverseTotientSums();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    // Every nonempty sum at k is at least k.
    while (mPending.isEmpty() || mPending.first().compareTo(mN) > 0) {
      ++mN;
      final Z sum = mSums.next();
      if (sum.isProbablePrime()) {
        mPending.add(sum);
      }
    }
    return mPending.pollFirst();
  }
}
