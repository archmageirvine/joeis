package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Greedy digits of a nonterminating expansion in a real base greater than one.
 * @author Gregory Morse
 */
public class RealBaseExpansionSequence extends RealConstantSequence {

  private final CR mBase;
  private final CR mStart;
  private int mBits = 32;
  private int mIndex = 0;
  private int mPosition = 0;
  private Z mLow;
  private Z mHigh;
  private Z mRadix;

  /**
   * Construct the expansion.
   * @param offset sequence offset
   * @param x positive real to expand
   * @param base radix
   * @param exponent power of the radix corresponding to the first digit
   */
  protected RealBaseExpansionSequence(final int offset, final CR x, final CR base, final int exponent) {
    super(offset, x);
    mBase = base;
    mStart = x.divide(base.pow(exponent));
  }

  @Override
  public Z next() {
    while (true) {
      if (mPosition == 0) {
        final Z start = mStart.getApprox(-mBits);
        mLow = start.subtract(1);
        mHigh = start.add(1);
        mRadix = mBase.getApprox(-mBits);
      }
      final Z digit = mLow.shiftRight(mBits);
      if (!digit.equals(mHigh.shiftRight(mBits))) {
        // The interval crosses a digit boundary. Replay at higher precision.
        mBits *= 2;
        mPosition = 0;
        continue;
      }
      final Z whole = digit.shiftLeft(mBits);
      mLow = mLow.subtract(whole).multiply(mRadix.subtract(1)).shiftRight(mBits);
      mHigh = mHigh.subtract(whole).multiply(mRadix.add(1)).shiftRight(mBits).add(1);
      if (++mPosition > mIndex) {
        ++mIndex;
        return digit;
      }
    }
  }
}
