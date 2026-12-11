package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Records of the map adding one bit to each binary run.
 */
class BinaryRunLengthRecords extends Sequence1 {

  private final boolean mValues;
  private int mLength = 0;
  private int mSuffix = -1;
  private Z mAlternating = Z.ZERO;

  BinaryRunLengthRecords(final boolean values) {
    mValues = values;
  }

  @Override
  public Z next() {
    final int scale = mValues ? 2 : 1;
    if (mSuffix >= 0) {
      // Extend a zero run by inserting a zero below the run.
      final int shift = scale * mSuffix;
      final Z mask = Z.ONE.shiftLeft(shift).subtract(1);
      final Z result = mAlternating.andNot(mask).shiftLeft(1).or(mAlternating.and(mask));
      mSuffix -= 2;
      return result;
    }
    // At length L the preceding length's maximum has 2L-2 bits.
    // Before the alternating word, the first repeat must be a zero.
    // With two repeats its image therefore loses at the first differing
    // bit to the previous maximum, and more repeats lose by length.
    // One repeated zero beats that maximum and preserves lexicographic
    // order. The alternating word is then the last record at length L.
    mAlternating = mAlternating.shiftLeft(scale);
    if ((++mLength & 1) != 0) {
      mAlternating = mAlternating.add((1 << scale) - 1);
    }
    mSuffix = mLength - 2;
    return mAlternating;
  }
}
