package irvine.oeis.transform;

import irvine.factor.util.SquarefreeIntervalCounter;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a246.A246547;

/**
 * Counts of squarefree integers, or of neither squarefree integers nor prime powers, in gaps.
 * @author Gregory Morse
 */
public class SquarefreeGapSequence extends AbstractSequence {
  private final Sequence mEndpoints;
  private final boolean mSquarefree;
  private final SquarefreeIntervalCounter mCounter = new SquarefreeIntervalCounter();
  private final Sequence mPrimePowers;
  private Z mLower;
  private Z mPower;

  /**
   * Count squarefree terms in closed gaps, or count neither squarefree nor prime powers in open gaps.
   * @param offset sequence offset
   * @param endpoints positive increasing endpoints
   * @param squarefree choose squarefree terms rather than the complementary category
   */
  public SquarefreeGapSequence(final int offset, final Sequence endpoints, final boolean squarefree) {
    super(offset);
    mEndpoints = endpoints;
    mLower = endpoints.next();
    mSquarefree = squarefree;
    mPrimePowers = squarefree ? null : new A246547();
    mPower = squarefree ? null : mPrimePowers.next();
  }

  @Override
  public Z next() {
    final Z upper = mEndpoints.next();
    if (upper == null) {
      return null;
    }
    final Z lower = mLower;
    mLower = upper;
    if (mSquarefree) {
      return mCounter.count(lower, upper);
    }
    while (mPower.compareTo(lower) <= 0) {
      mPower = mPrimePowers.next();
    }
    long powers = 0;
    while (mPower.compareTo(upper) < 0) {
      ++powers;
      mPower = mPrimePowers.next();
    }
    // Primes are already counted as squarefree; the powers here all have exponent at least 2.
    return upper.subtract(lower).subtract(1).subtract(mCounter.count(lower.add(1), upper.subtract(1))).subtract(powers);
  }
}
