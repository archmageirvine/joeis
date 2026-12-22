package irvine.oeis.recur;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Increasing sequences whose gaps depend on membership of recent indices.
 * @author Gregory Morse
 */
public class MembershipGapSequence extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private final ToIntFunction<IntPredicate> mGap;
  private Z mN = Z.ZERO;
  private Z mTerm;

  /**
   * Construct the sequence.
   * @param initial first term
   * @param gap next gap from the predicate that index n minus the supplied lag has already occurred
   */
  protected MembershipGapSequence(final long initial, final ToIntFunction<IntPredicate> gap) {
    mTerm = Z.valueOf(initial);
    mGap = gap;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (!mN.equals(Z.ONE)) {
      mTerm = mTerm.add(mGap.applyAsInt(lag -> mSeen.contains(mN.subtract(lag))));
    }
    mSeen.add(mTerm);
    return mTerm;
  }
}
