package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.memory.SequenceOrdinals;
import irvine.oeis.transform.FactorialBaseDigits;

/**
 * Permutations obtained by mapping the ranks in two complementary sequences.
 * @author Gregory Morse
 */
public class RecursiveRankPermutation extends MemorySequence {

  /** Which ranks are permuted recursively before applying the target maps. */
  protected enum Recurse {
    /** Use both ranks directly. */
    NEITHER,
    /** Recurse on the first class only. */
    FIRST,
    /** Recurse on the second class only. */
    SECOND,
    /** Recurse on both classes. */
    BOTH
  }

  private final Sequence mFirst;
  private final Function<Z, Z> mLeft;
  private final Function<Z, Z> mRight;
  private final Recurse mRecurse;
  private Z mNext;
  private int mRank = 0;

  /**
   * Construct the permutation fixing the initial index.
   * @param offset zero or one; the second class uses this starting rank
   * @param first increasing positions of the first class, starting with rank one
   * @param left target for first-class ranks
   * @param right target for complementary ranks
   * @param recurse which ranks to permute
   */
  protected RecursiveRankPermutation(final int offset, final Sequence first, final Function<Z, Z> left, final Function<Z, Z> right, final Recurse recurse) {
    super(offset);
    mFirst = first;
    mNext = first.next();
    mLeft = left;
    mRight = right;
    mRecurse = recurse;
  }

  /**
   * Map a positive rank to the corresponding term of an increasing sequence.
   * @param seq sequence starting at rank one
   * @return rank lookup
   */
  protected static Function<Z, Z> terms(final Sequence seq) {
    return new SequenceOrdinals(seq)::at;
  }

  /** Even numbers. */
  protected static final Function<Z, Z> EVEN = Z::multiply2;
  /** Odd numbers. */
  protected static final Function<Z, Z> ODD = n -> n.multiply2().add(1);
  /** Factorial shift leaving no maximal digits. */
  protected static final Function<Z, Z> SHIFT = FactorialBaseDigits::shiftLeft;
  /** Conjugating the shift by digit complementation leaves no digits equal to one. */
  protected static final Function<Z, Z> NO_ONES = n -> FactorialBaseDigits.complement(SHIFT.apply(FactorialBaseDigits.complement(n)));

  /**
   * Select the zero-based complement of a factorial shift f.
   * @param shift increasing map with f(0)=0 and f(i) at least twice i
   * @return complementary sequence
   */
  protected static Function<Z, Z> complement(final Function<Z, Z> shift) {
    return n -> {
      Z lo = Z.ONE;
      Z hi = n.add(1);
      // Exactly f(i)-i missing numbers precede f(i).
      while (lo.compareTo(hi) < 0) {
        final Z mid = lo.add(hi).divide2();
        if (shift.apply(mid).subtract(mid).compareTo(n) <= 0) {
          lo = mid.add(1);
        } else {
          hi = mid;
        }
      }
      return n.add(lo);
    };
  }

  @Override
  protected Z computeNext() {
    final int n = size() + getOffset();
    if (size() == 0) {
      return Z.valueOf(n);
    }
    if (mNext.equals(Z.valueOf(n))) {
      mNext = mFirst.next();
      ++mRank;
      return mLeft.apply(mRecurse == Recurse.BOTH || mRecurse == Recurse.FIRST ? a(mRank) : Z.valueOf(mRank));
    }
    final int rank = n - 1 - mRank;
    return mRight.apply(mRecurse == Recurse.BOTH || mRecurse == Recurse.SECOND ? a(rank) : Z.valueOf(rank));
  }
}
