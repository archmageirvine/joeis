package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * Recurrence in which every lookup refers to a strictly earlier term.
 * @author Gregory Morse
 */
public class EarlierTermRecurrence extends AbstractSequence implements DirectSequence {

  /** Rule for computing a term from the preceding terms. */
  @FunctionalInterface
  public interface Rule {
    /**
     * Compute the term at the given index.
     * @param n index
     * @param earlier lookup for terms before this index
     * @return the next term
     */
    Z compute(long n, LongFunction<Z> earlier);
  }

  private final List<Z> mTerms = new ArrayList<>();
  private final Rule mRule;
  private long mN;

  /**
   * Construct a recurrence with the given initial conditions.
   * @param offset first sequence index
   * @param initial consecutive initial conditions starting at the offset
   * @param rule recurrence for the subsequent terms
   */
  public EarlierTermRecurrence(final int offset, final long[] initial, final Rule rule) {
    super(offset);
    mN = offset - 1L;
    mRule = rule;
    for (final long term : initial) {
      mTerms.add(Z.valueOf(term));
    }
  }

  private Z earlier(final long n) {
    if (n < getOffset() || n >= (long) getOffset() + mTerms.size()) {
      throw new IllegalArgumentException("Expected an earlier term: " + n);
    }
    return mTerms.get((int) (n - getOffset()));
  }

  @Override
  public Z a(final long n) {
    if (n < getOffset()) {
      throw new IllegalArgumentException("Index precedes the offset: " + n);
    }
    final int index = Math.toIntExact(n - getOffset());
    while (mTerms.size() <= index) {
      mTerms.add(mRule.compute((long) getOffset() + mTerms.size(), this::earlier));
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    final Z term = a(mN + 1);
    ++mN;
    return term;
  }
}
