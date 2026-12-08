package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a377.A377091;

/**
 * Selects local events in the greedy square-distance sequence.
 * @author Gregory Morse
 */
public class SquareDistanceLocalSequence extends Sequence1 {

  /** Selected event and emitted statistic. */
  protected enum Measure {
    OPPOSITE_INDEX, OPPOSITE_VALUE, ISOLATED_INDEX, ISOLATED_VALUE
  }

  private final Measure mMeasure;
  private final Sequence mSource = new A377091();
  private Z mCurrent = mSource.next();
  private Z mPrevious;
  private long mIndex = 0;

  /**
   * Construct the required event sequence.
   * @param measure event and statistic
   */
  protected SquareDistanceLocalSequence(final Measure measure) {
    mMeasure = measure;
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = mCurrent;
      final Z before = mPrevious;
      final long index = mIndex++;
      mCurrent = mSource.next();
      mPrevious = value;
      if (mMeasure == Measure.OPPOSITE_INDEX || mMeasure == Measure.OPPOSITE_VALUE) {
        if (mCurrent.equals(value.negate())) {
          return mMeasure == Measure.OPPOSITE_INDEX ? Z.valueOf(index) : value;
        }
      } else if (before != null && !value.subtract(before).abs().isOne() && !mCurrent.subtract(value).abs().isOne()) {
        return mMeasure == Measure.ISOLATED_INDEX ? Z.valueOf(index) : value;
      }
    }
  }
}
