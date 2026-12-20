package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Greedily retain candidates compatible with every earlier retained term.
 * @author Gregory Morse
 */
public class GreedyPairSequence extends AbstractSequence implements DirectSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final Sequence mCandidates;
  private final BiPredicate<Z, Z> mAccept;
  private long mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param candidates candidates in order
   * @param accept test of the candidate and an earlier term, respectively
   */
  public GreedyPairSequence(final int offset, final Sequence candidates, final BiPredicate<Z, Z> accept) {
    super(offset);
    mCandidates = candidates;
    mAccept = accept;
    mN = offset;
  }

  private boolean accept(final Z candidate) {
    for (final Z t : mTerms) {
      if (!mAccept.test(candidate, t)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z a(final long n) {
    final int k = Math.toIntExact(n - getOffset());
    while (mTerms.size() <= k) {
      final Z candidate = mCandidates.next();
      if (candidate == null) {
        return null;
      }
      if (accept(candidate)) {
        mTerms.add(candidate);
      }
    }
    return mTerms.get(k);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(mN++);
  }
}
