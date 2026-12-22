package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Finite generalized Fibonacci words over 1 and 3, encoded in decimal.
 * @author Gregory Morse
 */
public class FiniteFibonacciTurns extends Sequence0 {

  private final int mKeepClass;
  private int mN = 0;
  private Z mPrevious = Z.ONE;
  private Z mCurrent;
  private Z mPreviousPlace = Z.TEN;
  private Z mCurrentPlace;

  /**
   * Construct the word sequence.
   * @param order the length of the second word
   */
  protected FiniteFibonacciTurns(final int order) {
    mKeepClass = (order & 1) == 0 ? 1 : 0;
    mCurrent = new Z("13".repeat(order / 2) + ((order & 1) == 0 ? "" : "1"));
    mCurrentPlace = Z.TEN.pow(order);
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return mPrevious;
    }
    if (mN > 2) {
      final Z suffix = mN % 3 == mKeepClass ? mPrevious
        : mPreviousPlace.subtract(1).divide(9).multiply(4).subtract(mPrevious);
      final Z word = mCurrent.multiply(mPreviousPlace).add(suffix);
      final Z place = mCurrentPlace.multiply(mPreviousPlace);
      mPrevious = mCurrent;
      mPreviousPlace = mCurrentPlace;
      mCurrent = word;
      mCurrentPlace = place;
    }
    return mCurrent;
  }
}
