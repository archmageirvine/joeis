package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Partial sums along each row of a triangle starting with a row of length one.
 * @author Gregory Morse
 */
public class RowPartialSumTriangle extends AbstractSequence {

  private final Sequence mSeq;
  private int mN = 0;
  private int mRemaining = 0;
  private Z mSum = Z.ZERO;

  /**
   * Construct the triangle.
   * @param seq underlying triangle read by rows
   */
  public RowPartialSumTriangle(final Sequence seq) {
    super(seq.getOffset());
    mSeq = seq;
  }

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mRemaining = ++mN;
      mSum = Z.ZERO;
    }
    --mRemaining;
    mSum = mSum.add(mSeq.next());
    return mSum;
  }
}
