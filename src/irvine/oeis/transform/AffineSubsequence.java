package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Takes the terms of a sequence at indices <code>stride * n + shift</code>.
 * @author Gregory Morse
 */
public class AffineSubsequence extends AbstractSequence {
  private final Sequence mSource;
  private final long mStride;
  private long mSkip;

  /**
   * Construct the subsequence.
   * @param offset first output index
   * @param source underlying indexed sequence
   * @param stride positive difference between successive source indices
   * @param shift additive shift of the source index
   */
  protected AffineSubsequence(final int offset, final Sequence source, final int stride, final int shift) {
    super(offset);
    mSource = source;
    mStride = stride;
    mSkip = mStride * offset + shift - source.getOffset();
  }

  @Override
  public Z next() {
    final Z term = mSource.skip(mSkip).next();
    mSkip = mStride - 1;
    return term;
  }
}
