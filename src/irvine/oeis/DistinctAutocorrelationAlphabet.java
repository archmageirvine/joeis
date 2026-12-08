package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts fixed-length words with distinct autocorrelations by alphabet size.
 * @author Gregory Morse
 */
public class DistinctAutocorrelationAlphabet extends AbstractSequence {

  private static final int BLOCK = 8;
  private static final int GRID_LIMIT = 64;

  private final int mLength;
  private final int mMinimum;
  private int mN = 0;
  private long[] mCounts = {};

  /**
   * Construct the sequence.
   * @param length length of the words
   * @param minimum smallest allowed digit
   */
  protected DistinctAutocorrelationAlphabet(final int length, final int minimum) {
    super(1);
    mLength = length;
    mMinimum = minimum;
  }

  @Override
  public Z next() {
    ++mN;
    if (mLength < 4 || mLength > 7 || mMinimum < 0 || mMinimum > 1 || mN > GRID_LIMIT) {
      return DistinctAutocorrelation.count(mLength, mMinimum, Math.addExact(mMinimum, mN - 1));
    }
    if (mN >= mCounts.length) {
      mCounts = DistinctAutocorrelationGrid.count(mLength, mMinimum, ((mN + BLOCK - 1) / BLOCK) * BLOCK);
    }
    return Z.valueOf(mCounts[mN]);
  }
}
