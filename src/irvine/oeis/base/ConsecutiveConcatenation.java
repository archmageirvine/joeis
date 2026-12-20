package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Concatenate a sliding window of consecutive nonnegative terms in decimal.
 * @author Gregory Morse
 */
public class ConsecutiveConcatenation extends AbstractSequence {

  private final Sequence mSeq;
  private final Z[] mWindow;
  private final boolean mReverse;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param seq underlying sequence
   * @param width number of terms to concatenate
   * @param reverse concatenate in reverse order
   */
  public ConsecutiveConcatenation(final int offset, final Sequence seq, final int width, final boolean reverse) {
    super(offset);
    mSeq = seq;
    mWindow = new Z[width];
    mReverse = reverse;
    for (int k = 1; k < width; ++k) {
      mWindow[k] = mSeq.next();
    }
  }

  @Override
  public Z next() {
    System.arraycopy(mWindow, 1, mWindow, 0, mWindow.length - 1);
    mWindow[mWindow.length - 1] = mSeq.next();
    final StringBuilder sb = new StringBuilder();
    for (int k = 0; k < mWindow.length; ++k) {
      final Z term = mWindow[mReverse ? mWindow.length - k - 1 : k];
      if (term == null) {
        return null;
      }
      sb.append(term);
    }
    return new Z(sb);
  }
}
