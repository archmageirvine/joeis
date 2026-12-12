package irvine.oeis;

import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;

/**
 * Replace specified entries of the positive integers by finite arithmetic progressions.
 * @author Gregory Morse
 */
public class IncreasingLabelExpansion extends Sequence1 {

  private final LongUnaryOperator mPosition;
  private final int mStep;
  private long mSource = 0;
  private long mLength = 1;
  private long mPositionOfBlock = 1;
  private long mRemaining = 0;

  /**
   * Construct the sequence.
   * @param position increasing positions of replacement blocks, one-based
   * @param step common difference of each inserted progression starting at 1
   */
  protected IncreasingLabelExpansion(final LongUnaryOperator position, final int step) {
    mPosition = position;
    mStep = step;
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      if (++mSource == mPositionOfBlock) {
        mRemaining = mLength++;
        mPositionOfBlock = mPosition.applyAsLong(mLength);
      } else {
        return Z.valueOf(mSource);
      }
    }
    return Z.valueOf(mLength - 1 - mRemaining--).multiply(mStep).add(1);
  }
}
