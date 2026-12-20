package irvine.oeis.a237;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A237522 Numbers k such that phi(k) + sigma(k) = reversal(k) - 1.
 * @author Georg Fischer
 */
public class A237522 extends Sequence1 {

  private static final int BLOCK = 100000;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK);
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK);
  private long mStart = 1;
  private int mIndex = BLOCK;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK) {
        // sigma(n) + phi(n) >= 2n. Skip blocks with leading digit >= 5.
        // The last number of each block ends in zero, hence cannot qualify.
        while (mStart > BLOCK && Functions.REVERSE.l(mStart) % 10 >= 5) {
          mStart = Math.addExact(mStart, BLOCK);
        }
        mPhi.sieve(mStart, 1);
        mSigma.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mStart + k;
      if (mIndex == BLOCK) {
        mStart = Math.addExact(mStart, BLOCK);
      }
      if (Math.addExact(mPhi.value(k), mSigma.value(k)) == Functions.REVERSE.l(n) - 1) {
        return Z.valueOf(n);
      }
    }
  }
}
