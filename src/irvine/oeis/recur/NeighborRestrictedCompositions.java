package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts compositions from cumulative counts indexed by their last part.
 * @author Gregory Morse
 */
public class NeighborRestrictedCompositions extends Sequence0 {

  /** Rules on an ordered pair of neighboring parts. */
  protected enum Rule {
    /** The parts are relatively prime. */
    COPRIME,
    /** The difference is not one in absolute value. */
    NOT_ONE,
    /** The absolute difference is at least two. */
    AT_LEAST_TWO,
    /** Both ratios are strictly less than two. */
    INSIDE_STRICT,
    /** At least one ratio is strictly greater than two. */
    OUTSIDE_STRICT,
    /** At least one ratio is greater than or equal to two. */
    OUTSIDE_CLOSED,
    /** The first part is at least twice the second or the second is more than twice the first. */
    OUTSIDE_MIXED,
    /** The first part is at least twice the second or the second equals twice the first. */
    OUTSIDE_ONE_CLOSED,
    /** The first part is more than twice the second or the second equals twice the first. */
    OUTSIDE_ONE_STRICT,
    /** The first part is less than twice the second and the second is at most twice the first. */
    INSIDE_MIXED
  }

  private final Rule mRule;
  private final List<Z[]> mSuffix = new ArrayList<>();
  private final List<Z> mTotals = new ArrayList<>();
  private int mN = -1;

  /**
   * Choose the restriction.
   * @param rule restriction on neighboring parts
   */
  protected NeighborRestrictedCompositions(final Rule rule) {
    mRule = rule;
    mSuffix.add(new Z[0]);
    mTotals.add(Z.ONE);
  }

  private Z suffix(final int n, final int k) {
    if (k == 1) {
      return mTotals.get(n);
    }
    if (k > n) {
      return Z.ZERO;
    }
    final Z[] row = mSuffix.get(n);
    // The part n itself is the singleton composition.
    return k <= row.length ? row[k - 1] : Z.ONE;
  }

  private Z point(final int n, final int k) {
    if (k < 1 || k > n) {
      return Z.ZERO;
    }
    return k == n ? Z.ONE : mSuffix.get(n)[k - 1];
  }

  private boolean pointsOnly() {
    return mRule == Rule.NOT_ONE || mRule == Rule.AT_LEAST_TWO;
  }

  private void release(final int n, final int k) {
    final Z[] row = mSuffix.get(n);
    if (k > 0 && k <= row.length) {
      row[k - 1] = null;
    }
  }

  private void releaseUsed(final int n, final int last) {
    // At fixed n the appended part increases one at a time. Each cut point's
    // last use is at the slower boundary (half the appended part).
    switch (mRule) {
      case INSIDE_STRICT:
      case OUTSIDE_CLOSED:
        if ((last & 1) == 1) {
          release(n, last / 2 + 1);
        }
        break;
      case INSIDE_MIXED:
      case OUTSIDE_MIXED:
      case OUTSIDE_STRICT:
      case OUTSIDE_ONE_CLOSED:
      case OUTSIDE_ONE_STRICT:
        if ((last & 1) == 0) {
          release(n, last / 2);
        }
        break;
      case NOT_ONE:
      case AT_LEAST_TWO:
        release(n, last - 1);
        break;
      default:
        break;
    }
  }

  private Z range(final int n, final int lo, final int hi) {
    return lo > hi ? Z.ZERO : suffix(n, lo).subtract(suffix(n, hi + 1));
  }

  private Z count(final int n, final int last) {
    switch (mRule) {
      case INSIDE_STRICT:
        return range(n, last / 2 + 1, 2 * last - 1);
      case INSIDE_MIXED:
        return range(n, (last + 1) / 2, 2 * last - 1);
      case OUTSIDE_STRICT:
        return range(n, 1, (last - 1) / 2).add(suffix(n, 2 * last + 1));
      case OUTSIDE_CLOSED:
        return range(n, 1, last / 2).add(suffix(n, 2 * last));
      case OUTSIDE_MIXED:
        return range(n, 1, (last - 1) / 2).add(suffix(n, 2 * last));
      case OUTSIDE_ONE_CLOSED:
      case OUTSIDE_ONE_STRICT:
        return suffix(n, 2 * last + (mRule == Rule.OUTSIDE_ONE_STRICT ? 1 : 0))
          .add((last & 1) == 0 ? range(n, last / 2, last / 2) : Z.ZERO);
      case NOT_ONE:
        return mTotals.get(n).subtract(point(n, last - 1)).subtract(point(n, last + 1));
      case AT_LEAST_TWO:
        return mTotals.get(n).subtract(point(n, last - 1)).subtract(point(n, last)).subtract(point(n, last + 1));
      default:
        Z sum = Z.ZERO;
        Z up = Z.ZERO;
        for (int p = n; p >= 1; --p) {
          final Z current = suffix(n, p);
          if (Functions.GCD.i(p, last) == 1) {
            sum = sum.add(current.subtract(up));
          }
          up = current;
        }
        return sum;
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // When the previous part must be at least half the last, nonsingletons have last <= 2*n/3.
    final boolean capped = mRule == Rule.INSIDE_STRICT || mRule == Rule.INSIDE_MIXED
      || mRule == Rule.OUTSIDE_ONE_CLOSED || mRule == Rule.OUTSIDE_ONE_STRICT;
    final int max = capped ? Math.min(mN - 1, 2 * mN / 3) : mN - 1;
    final Z[] row = new Z[max];
    Z total = Z.ONE;
    for (int last = max; last >= 1; --last) {
      final int rest = mN - last;
      final Z count = count(rest, last);
      total = total.add(count);
      row[last - 1] = pointsOnly() ? count : total;
      releaseUsed(rest, last);
    }
    mSuffix.add(row);
    mTotals.add(total);
    return total;
  }
}
