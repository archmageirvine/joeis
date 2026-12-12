package irvine.oeis;

import irvine.math.z.Z;

/**
 * Sums of successive disjoint blocks of fixed length in a sequence.
 * @author Gregory Morse
 */
public class ConsecutiveBlockSumSequence extends AbstractSequence {

  private final Sequence mSource;
  private final int mLength;

  /**
   * Construct the block sums.
   * @param offset first index
   * @param source underlying sequence
   * @param length number of terms in each block
   */
  protected ConsecutiveBlockSumSequence(final int offset, final Sequence source, final int length) {
    super(offset);
    if (length <= 0) {
      throw new IllegalArgumentException("Block length must be positive");
    }
    mSource = source;
    mLength = length;
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    for (int k = 0; k < mLength; ++k) {
      final Z value = mSource.next();
      if (value == null) {
        return null;
      }
      result = result.add(value);
    }
    return result;
  }
}
