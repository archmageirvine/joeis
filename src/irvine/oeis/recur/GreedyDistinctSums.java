package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Greedily select a subsequence with distinct pairwise sums.
 * @author Gregory Morse
 */
public class GreedyDistinctSums extends AbstractSequence {

  private final Sequence mCandidates;
  private final boolean mRepeat;
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final HashSet<Z> mSums = new HashSet<>();

  /**
   * Construct the sequence.
   * @param offset first index
   * @param candidates strictly increasing candidates
   * @param repeat whether a pair may use the same term twice
   */
  public GreedyDistinctSums(final int offset, final Sequence candidates, final boolean repeat) {
    super(offset);
    mCandidates = candidates;
    mRepeat = repeat;
  }

  private boolean accept(final Z t) {
    for (final Z u : mTerms) {
      if (mSums.contains(t.add(u))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    Z t;
    do {
      t = mCandidates.next();
      if (t == null) {
        return null;
      }
    } while (!accept(t));
    for (final Z u : mTerms) {
      mSums.add(t.add(u));
    }
    if (mRepeat) {
      mSums.add(t.multiply2());
    }
    mTerms.add(t);
    return t;
  }
}
