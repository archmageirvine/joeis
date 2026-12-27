package irvine.oeis.transform;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Greedy representations using successive ceilings with alternating signs,
 * or successive floors with positive signs.
 * @author Gregory Morse
 */
public class GreedyRepresentation extends AbstractSequence {

  /** Statistic of the signed summands. */
  public enum Statistic {
    /** Signed terms in order. */
    TERMS,
    /** Last summand. */
    TRACE,
    /** Number of terms. */
    LENGTH,
    /** Sum of absolute values. */
    ABS_SUM,
    /** Sum of positive terms. */
    POSITIVE,
    /** Magnitude of the negative part. */
    NEGATIVE,
    /** Number of square terms. */
    SQUARES,
    /** Square count minus nonsquare count. */
    BALANCE
  }

  private final Sequence mBase;
  private final boolean mAlternating;
  private final Statistic mStatistic;
  private final NavigableSet<Z> mValues = new TreeSet<>();
  private final Deque<Z> mTerms = new ArrayDeque<>();
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset initial integer to represent
   * @param base nondecreasing unbounded denominations including one
   * @param alternating use ceilings rather than floors
   * @param statistic desired statistic
   */
  public GreedyRepresentation(final int offset, final Sequence base, final boolean alternating, final Statistic statistic) {
    super(offset);
    mBase = base;
    mAlternating = alternating;
    mStatistic = statistic;
    mN = Z.valueOf(offset);
    mValues.add(Z.ZERO);
  }

  private void expand(final Z n) {
    while (mValues.last().compareTo(n) < 0) {
      mValues.add(mBase.next());
    }
    Z r = n;
    boolean positive = true;
    do {
      final Z t = mAlternating ? mValues.ceiling(r) : mValues.floor(r);
      mTerms.add(positive ? t : t.negate());
      final Z next = r.subtract(t).abs();
      if (mAlternating) {
        positive = !positive;
        // The square expansion of 2 terminates as 4 - 2.
        if (next.equals(r) && !r.isZero()) {
          mTerms.add(positive ? r : r.negate());
          break;
        }
      }
      r = next;
    } while (!r.isZero());
  }

  @Override
  public Z next() {
    if (mTerms.isEmpty()) {
      expand(mN);
      mN = mN.add(1);
    }
    if (mStatistic == Statistic.TERMS) {
      return mTerms.removeFirst();
    }
    final Z result;
    switch (mStatistic) {
      case TRACE:
        result = mTerms.getLast();
        break;
      case LENGTH:
        result = Z.valueOf(mTerms.size());
        break;
      case SQUARES:
      case BALANCE:
        final long squares = mTerms.stream().filter(Z::isSquare).count();
        result = Z.valueOf(mStatistic == Statistic.SQUARES ? squares : 2 * squares - mTerms.size());
        break;
      default:
        Z sum = Z.ZERO;
        for (final Z t : mTerms) {
          if (mStatistic == Statistic.ABS_SUM || (mStatistic == Statistic.POSITIVE) == (t.signum() > 0)) {
            sum = sum.add(t.abs());
          }
        }
        result = sum;
        break;
    }
    mTerms.clear();
    return result;
  }
}
