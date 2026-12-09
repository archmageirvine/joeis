package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * An initial zero followed by blocks of prescribed positive lengths.
 * @author Gregory Morse
 */
public class BlockLengthTransform extends Sequence0 {

  /** Values to emit within each block. */
  protected enum Mode {
    /** Zero-based index within the block. */
    INCREASING,
    /** Zero-based index in the opposite direction. */
    DECREASING,
    /** One-based block number. */
    BLOCK_NUMBER,
    /** Reversal of the global indices within the block. */
    REVERSE;
  }

  private final Sequence mLengths;
  private final Mode mMode;
  private Z mIndex = Z.NEG_ONE;
  private Z mEnd = Z.ZERO;
  private Z mLength = Z.ZERO;
  private Z mBlock = Z.ZERO;

  /**
   * Construct the sequence.
   * @param lengths lengths of the successive blocks
   * @param mode values to emit within each block
   */
  protected BlockLengthTransform(final Sequence lengths, final Mode mode) {
    mLengths = lengths;
    mMode = mode;
  }

  @Override
  public Z next() {
    mIndex = mIndex.add(1);
    if (mIndex.isZero()) {
      return Z.ZERO;
    }
    if (mIndex.compareTo(mEnd) > 0) {
      mLength = mLengths.next();
      mEnd = mEnd.add(mLength);
      mBlock = mBlock.add(1);
    }
    final Z remaining = mEnd.subtract(mIndex);
    switch (mMode) {
      case BLOCK_NUMBER:
        return mBlock;
      case INCREASING:
        return mLength.subtract(remaining).subtract(1);
      case DECREASING:
        return remaining;
      default:
        return mIndex.subtract(mLength).add(remaining.shiftLeft(1)).add(1);
    }
  }
}
