package irvine.oeis;

import java.util.function.IntFunction;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;

/**
 * Compare the values of a multiplicative function on two arithmetic progressions.
 * @author Gregory Morse
 */
public class SegmentedArithmeticEquality extends Sequence1 {
  private static final int BLOCK_SIZE = 1 << 16;
  private final int mLeftShift;
  private final int mRightStep;
  private final int mRightShift;
  private final SegmentedMultiplicativeSieve mLeft;
  private final SegmentedMultiplicativeSieve mRight;
  private long mStart;
  private int mIndex = BLOCK_SIZE;

  /**
   * Select n with f(n + leftShift) = f(rightStep * n + rightShift).
   * @param start first candidate
   * @param leftShift shift of the first input
   * @param rightStep either 1 or 2
   * @param rightShift shift of the second input, odd if its step is 2
   * @param sieve factory for the multiplicative function
   */
  public SegmentedArithmeticEquality(final long start, final int leftShift, final int rightStep,
                                     final int rightShift, final IntFunction<SegmentedMultiplicativeSieve> sieve) {
    mStart = start - BLOCK_SIZE;
    mLeftShift = leftShift;
    mRightStep = rightStep;
    mRightShift = rightShift;
    mLeft = sieve.apply(BLOCK_SIZE + (rightStep == 1 ? rightShift - leftShift : 0));
    mRight = rightStep == 1 ? mLeft : sieve.apply(BLOCK_SIZE);
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mLeft.sieve(Math.addExact(mStart, mLeftShift), 1);
        if (mRightStep != 1) {
          mRight.sieve(Math.addExact(Math.multiplyExact(mStart, mRightStep), mRightShift), mRightStep);
        }
        mIndex = 0;
      }
      final int k = mIndex++;
      final int j = mRightStep == 1 ? k + mRightShift - mLeftShift : k;
      if (mLeft.value(k) == mRight.value(j)) {
        return Z.valueOf(mStart + k);
      }
    }
  }
}
