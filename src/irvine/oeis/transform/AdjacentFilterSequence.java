package irvine.oeis.transform;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * First term of each adjacent pair whose members satisfy a predicate.
 * @author Gregory Morse
 */
public class AdjacentFilterSequence extends AbstractSequence {
  private final Sequence mSeq;
  private final Predicate<Z> mPredicate;
  private Z mPrevious;
  private boolean mAccepted;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param seq underlying sequence
   * @param predicate condition to satisfy on both terms
   */
  public AdjacentFilterSequence(final int offset, final Sequence seq, final Predicate<Z> predicate) {
    super(offset);
    mSeq = seq;
    mPredicate = predicate;
    mPrevious = mSeq.next();
    mAccepted = mPrevious != null && predicate.test(mPrevious);
  }

  @Override
  public Z next() {
    Z term;
    while ((term = mSeq.next()) != null) {
      final Z previous = mPrevious;
      final boolean accepted = mAccepted;
      mPrevious = term;
      mAccepted = mPredicate.test(term);
      if (accepted && mAccepted) {
        return previous;
      }
    }
    return null;
  }
}
