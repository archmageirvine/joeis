package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;

import irvine.math.z.Z;

/**
 * Lexicographically least word on the nonnegative integers avoiding fractional powers.
 * @author Gregory Morse
 */
public class FractionalPowerAvoidingWord extends Sequence0 {
  private final int mNumerator;
  private final int mDenominator;
  private final int mStep;
  private final BitSet mForbidden = new BitSet();
  private int[] mWord = new int[16];
  private int mN = 0;

  /**
   * Construct the word.
   * @param numerator exponent numerator
   * @param denominator exponent denominator (coprime to numerator)
   * @param threshold true to exclude all exponents at least this large
   */
  protected FractionalPowerAvoidingWord(final int numerator, final int denominator, final boolean threshold) {
    mNumerator = numerator;
    mDenominator = denominator;
    mStep = threshold ? 1 : denominator;
  }

  @Override
  public Z next() {
    mForbidden.clear();
    final long length = mN + 1L;
    final long maxPeriod = length * mDenominator / mNumerator;
    for (int period = mStep; period <= maxPeriod; period += mStep) {
      final int overlap = (int) (((long) period * (mNumerator - mDenominator) + mDenominator - 1) / mDenominator);
      // Only a new suffix can be a power. Its final character is forbidden
      // when the other overlap characters already agree at this period.
      final int start = mN + 1 - overlap;
      int k = mN - 1;
      while (k >= start && mWord[k] == mWord[k - period]) {
        --k;
      }
      if (k < start) {
        mForbidden.set(mWord[mN - period]);
      }
    }
    final int value = mForbidden.nextClearBit(0);
    if (mN == mWord.length) {
      mWord = Arrays.copyOf(mWord, 2 * mWord.length);
    }
    mWord[mN++] = value;
    return Z.valueOf(value);
  }
}
