package irvine.oeis;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;

/**
 * Equal Euler totients at a fixed positive distance.
 * @author Gregory Morse
 */
public class EqualTotientsSequence extends Sequence1 {
  private static final int BLOCK_SIZE = 1 << 16;
  private final int mStep;
  private final int mGap;
  private final SegmentedMultiplicativeSieve mPhi;
  private long mStart;
  private int mIndex = BLOCK_SIZE;

  /**
   * Construct the sequence.
   * @param distance positive even distance between inputs
   * @param odd restrict the first input to odd numbers
   */
  public EqualTotientsSequence(final int distance, final boolean odd) {
    mStep = odd ? 2 : 1;
    mGap = distance / mStep;
    mPhi = SegmentedMultiplicativeSieve.phi(BLOCK_SIZE + mGap);
    mStart = 1 - (long) mStep * BLOCK_SIZE;
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, (long) mStep * BLOCK_SIZE);
        mPhi.sieve(mStart, mStep);
        mIndex = 0;
      }
      final int k = mIndex++;
      if (mPhi.value(k) == mPhi.value(k + mGap)) {
        return Z.valueOf(mStart + (long) mStep * k);
      }
    }
  }
}
