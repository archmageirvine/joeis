package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts binary length-n words by occurrences of the binary expansion of n.
 * @author Gregory Morse
 */
public class BinaryWordOverlapSequence extends AbstractSequence {
  private final BinaryWordOverlapCounts mCounts;
  private final int mOccurrences;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first length
   * @param occurrences exact number of occurrences, or -1 to maximize it
   */
  protected BinaryWordOverlapSequence(final int offset, final int occurrences) {
    super(offset);
    mN = offset - 1;
    mOccurrences = occurrences;
    mCounts = new BinaryWordOverlapCounts(occurrences);
  }

  @Override
  public Z next() {
    final Z[] row = mCounts.row(++mN, mN);
    return mOccurrences < 0 ? row[row.length - 1] : mOccurrences < row.length ? row[mOccurrences] : Z.ZERO;
  }
}
