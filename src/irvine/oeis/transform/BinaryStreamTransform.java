package irvine.oeis.transform;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Apply a binary operation to adjacent terms or cumulatively over a sequence.
 * @author Gregory Morse
 */
public class BinaryStreamTransform extends AbstractSequence {
  private final Sequence mSource;
  private final boolean mCumulative;
  private final BinaryOperator<Z> mOp;
  private final UnaryOperator<Z> mProjection;
  private Z mPrevious;

  /**
   * Construct the transform, starting from zero in cumulative mode.
   * @param offset first sequence index
   * @param source source sequence
   * @param cumulative use the running result instead of the previous source term
   * @param op binary operation
   * @param projection operation on the result
   */
  protected BinaryStreamTransform(final int offset, final Sequence source, final boolean cumulative, final BinaryOperator<Z> op, final UnaryOperator<Z> projection) {
    super(offset);
    mSource = source;
    mCumulative = cumulative;
    mOp = op;
    mProjection = projection;
    mPrevious = cumulative ? Z.ZERO : source.next();
  }

  @Override
  public Z next() {
    if (mPrevious == null) {
      return null;
    }
    final Z next = mSource.next();
    if (next == null) {
      mPrevious = null;
      return null;
    }
    final Z result = mOp.apply(mPrevious, next);
    mPrevious = mCumulative ? result : next;
    return mProjection.apply(result);
  }
}
