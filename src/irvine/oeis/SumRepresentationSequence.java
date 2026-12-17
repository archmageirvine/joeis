package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Count ordered representations as sums of independently specified terms.
 * @author Gregory Morse
 */
public class SumRepresentationSequence extends AbstractSequence {

  private static final class Factor {
    private final Function<Z, Z> mTerm;
    private final List<Integer> mExponents = new ArrayList<>();
    private final List<Z> mCounts = new ArrayList<>();
    private Z mNext;

    private Factor(final Function<Z, Z> term) {
      mTerm = term;
      mNext = term.apply(Z.ZERO);
    }

    private Z append(final int n, final List<Z> previous) {
      while (mNext.compareTo(n) <= 0) {
        mExponents.add(mNext.intValueExact());
        mNext = mTerm.apply(Z.valueOf(mExponents.size()));
      }
      Z count = Z.ZERO;
      for (final int e : mExponents) {
        count = count.add(previous.get(n - e));
      }
      mCounts.add(count);
      return count;
    }
  }

  private final List<Factor> mFactors = new ArrayList<>();
  private final List<Z> mUnit = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param offset first index
   * @param terms nonnegative, nondecreasing unbounded functions indexed from zero
   */
  @SafeVarargs
  public SumRepresentationSequence(final int offset, final Function<Z, Z>... terms) {
    super(offset);
    for (final Function<Z, Z> term : terms) {
      mFactors.add(new Factor(term));
    }
  }

  @Override
  public Z next() {
    Z count;
    do {
      final int n = mUnit.size();
      count = n == 0 ? Z.ONE : Z.ZERO;
      mUnit.add(count);
      List<Z> previous = mUnit;
      for (final Factor factor : mFactors) {
        count = factor.append(n, previous);
        previous = factor.mCounts;
      }
    } while (mUnit.size() <= getOffset());
    return count;
  }
}
