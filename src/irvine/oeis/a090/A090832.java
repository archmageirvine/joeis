package irvine.oeis.a090;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090832 Numbers k such that p(k), p(k)+6, p(k)+12, p(k)+18 are consecutive primes, where p(k) denotes k-th prime.
 * @author Gregory Morse
 */
public class A090832 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final int mResidue;
  private final boolean mIndex;
  private long mN;
  private long mP;
  private int mRun;

  protected A090832(final int residue, final boolean index) {
    mResidue = residue;
    mIndex = index;
  }

  /** Construct the sequence. */
  public A090832() {
    this(0, true);
  }

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      ++mN;
      mRun = p - mP == 6 ? mRun + 1 : 0;
      mP = p;
      if (mRun >= 3 && (mResidue == 0 || p % 6 == mResidue)) {
        return Z.valueOf(mIndex ? mN - 3 : p - 18);
      }
    }
  }
}
