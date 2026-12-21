package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Greedy sequence choosing the first unused integer in order of absolute value,
 * with the positive value considered first at each distance from zero.
 * @author Gregory Morse
 */
public class AbsoluteGreedySequence extends AbstractSequence {

  private final Set<Z> mUsed = new HashSet<>();
  private final BiPredicate<Z, Z> mAccept;
  private final long[] mInitial;
  private int mInitIndex = 0;
  private Z mLeast = Z.ONE;
  private Z mPrevious;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param accept predicate on the previous and candidate terms
   * @param initial distinct initial terms, beginning with zero
   */
  protected AbsoluteGreedySequence(final int offset, final BiPredicate<Z, Z> accept, final long... initial) {
    super(offset);
    if (initial.length == 0 || initial[0] != 0) {
      throw new IllegalArgumentException("Expected zero as the first term");
    }
    mAccept = accept;
    mInitial = initial.clone();
    for (final long term : initial) {
      if (!mUsed.add(Z.valueOf(term))) {
        throw new IllegalArgumentException("Repeated initial term");
      }
    }
  }

  @Override
  public Z next() {
    if (mInitIndex < mInitial.length) {
      mPrevious = Z.valueOf(mInitial[mInitIndex++]);
      return mPrevious;
    }
    while (mUsed.contains(mLeast) && mUsed.contains(mLeast.negate())) {
      mLeast = mLeast.add(1);
    }
    for (Z k = mLeast; ; k = k.add(1)) {
      if (!mUsed.contains(k) && mAccept.test(mPrevious, k)) {
        mUsed.add(k);
        mPrevious = k;
        return k;
      }
      final Z neg = k.negate();
      if (!mUsed.contains(neg) && mAccept.test(mPrevious, neg)) {
        mUsed.add(neg);
        mPrevious = neg;
        return neg;
      }
    }
  }
}
