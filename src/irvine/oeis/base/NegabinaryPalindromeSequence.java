package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a048.A048700;
import irvine.oeis.a048.A048701;

/**
 * Magnitudes of palindromes in base -2 of a specified sign.
 * @author Gregory Morse
 */
public class NegabinaryPalindromeSequence extends Sequence1 {

  private final Sequence mBinary;
  private final boolean mNegative;
  private boolean mZeroPending;
  private int mLength = -1;
  private Z[] mWeights;
  private Z mLeast;

  /**
   * Construct the ordered palindromes of one sign.
   * @param negative true for magnitudes of negative palindromes
   */
  protected NegabinaryPalindromeSequence(final boolean negative) {
    mNegative = negative;
    mBinary = negative ? new A048701() : new A048700();
    mZeroPending = !negative;
    if (negative) {
      mBinary.next(); // The even-length binary source begins with zero.
    }
  }

  private void setLength(final int length) {
    mLength = length;
    mWeights = new Z[(length + 1) / 2 - 1];
    mLeast = Z.ONE.shiftLeft(length - 1);
    if (length > 1) {
      mLeast = mLeast.signedAdd(!mNegative, Z.ONE);
    }
    for (int j = 0; j < mWeights.length; ++j) {
      final int hi = length - 2 - j;
      final int lo = j + 1;
      final Z top = Z.ONE.shiftLeft(hi);
      final Z weight = hi == lo ? top : top.signedAdd(((hi - lo) & 1) == 0, Z.ONE.shiftLeft(lo));
      final boolean decreasing = ((hi & 1) != 0) != mNegative;
      if (decreasing) {
        mLeast = mLeast.subtract(weight);
      }
      // The more significant position dominates the reflected position.
      // Complementing decreasing free bits puts the magnitudes in sorted order.
      mWeights[j] = weight;
    }
  }

  @Override
  public Z next() {
    if (mZeroPending) {
      mZeroPending = false;
      return Z.ZERO;
    }
    final Z word = mBinary.next();
    final int length = word.bitLength();
    if (mLength != length) {
      setLength(length);
    }
    Z result = mLeast;
    for (int j = 0; j < mWeights.length; ++j) {
      if (word.testBit(length - 2 - j)) {
        result = result.add(mWeights[j]);
      }
    }
    return result;
  }
}
