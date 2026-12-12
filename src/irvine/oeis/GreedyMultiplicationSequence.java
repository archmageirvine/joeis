package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;

/**
 * Greedy sequence using an admissibility condition on adjacent positive factors.
 * @author Gregory Morse
 */
public class GreedyMultiplicationSequence extends Sequence1 {

  private final Function<Z, UnaryOperator<Z>> mCandidates;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast = Z.ONE;
  private Z mPrevious = null;

  /**
   * Construct the sequence, starting with one.
   * @param admissible test of the previous and candidate factors
   */
  protected GreedyMultiplicationSequence(final BiPredicate<Z, Z> admissible) {
    mCandidates = previous -> start -> {
      Z n = start;
      while (mUsed.contains(n) || !admissible.test(previous, n)) {
        n = n.add(1);
      }
      return n;
    };
  }

  /**
   * Construct the sequence with a search that can skip impossible terms.
   * @param candidates for a previous factor, the least compatible factor at or above a given value
   */
  protected GreedyMultiplicationSequence(final Function<Z, UnaryOperator<Z>> candidates) {
    mCandidates = candidates;
  }

  @Override
  public Z next() {
    Z n = mLeast;
    if (mPrevious != null) {
      final UnaryOperator<Z> candidate = mCandidates.apply(mPrevious);
      while (true) {
        n = candidate.apply(n);
        if (!mUsed.contains(n)) {
          break;
        }
        n = n.add(1);
      }
    }
    mUsed.add(n);
    if (n.equals(mLeast)) {
      do {
        mLeast = mLeast.add(1);
      } while (mUsed.contains(mLeast));
    }
    mPrevious = n;
    return n;
  }
}
