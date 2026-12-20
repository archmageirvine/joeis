package irvine.oeis.a335;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A335254 Numbers k such that the abundance (A033880) of k is equal to the deficiency (A033879) of k+1.
 * @author Georg Fischer
 */
public class A335254 extends Sequence1 {

  private static final int BLOCK = 100000;
  private final int mWidth;
  private final SegmentedMultiplicativeSieve mSigma;
  private long mStart = 1;
  private int mIndex = BLOCK;
  private long mSum;

  protected A335254(final int width) {
    mWidth = width;
    mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK + width - 1);
  }

  /** Construct the sequence. */
  public A335254() {
    this(2);
  }

  private long abundance(final int k) {
    return mSigma.value(k) - Math.multiplyExact(2, mStart + k);
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK) {
        // Overlap the segments so that windows crossing a boundary are included.
        mSigma.sieve(mStart, 1);
        mSum = 0;
        for (int j = 0; j < mWidth - 1; ++j) {
          mSum = Math.addExact(mSum, abundance(j));
        }
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mStart + k;
      final long sum = Math.addExact(mSum, abundance(k + mWidth - 1));
      mSum = Math.subtractExact(sum, abundance(k));
      if (mIndex == BLOCK) {
        mStart = Math.addExact(mStart, BLOCK);
      }
      if (sum == 0) {
        return Z.valueOf(n);
      }
    }
  }
}
