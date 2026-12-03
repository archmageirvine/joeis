package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Count terms of one increasing sequence between successive terms of another.
 * @author Gregory Morse
 */
public class IntervalCountSequence extends AbstractSequence {
  private final Sequence mEndpoints;
  private final Sequence mCounted;
  private final boolean mInclusive;
  private Z mLower;
  private Z mTerm;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param endpoints strictly increasing endpoints
   * @param counted increasing sequence whose terms are counted
   * @param inclusive whether both endpoints are included
   */
  public IntervalCountSequence(final int offset, final Sequence endpoints, final Sequence counted, final boolean inclusive) {
    super(offset);
    mEndpoints = endpoints;
    mCounted = counted;
    mInclusive = inclusive;
    mLower = mEndpoints.next();
    mTerm = mCounted.next();
  }

  @Override
  public Z next() {
    final Z upper = mEndpoints.next();
    if (upper == null) {
      return null;
    }
    while (mTerm != null && (mTerm.compareTo(mLower) < 0 || !mInclusive && mTerm.equals(mLower))) {
      mTerm = mCounted.next();
    }
    long count = 0;
    while (mTerm != null && mTerm.compareTo(upper) < 0) {
      ++count;
      mTerm = mCounted.next();
    }
    mLower = upper;
    // Keep an upper endpoint for the next interval's lower endpoint.
    return Z.valueOf(mInclusive && upper.equals(mTerm) ? count + 1 : count);
  }
}
