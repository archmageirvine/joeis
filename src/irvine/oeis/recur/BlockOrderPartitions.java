package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts of set partitions subject to an order on block sizes.
 * @author Gregory Morse
 */
public class BlockOrderPartitions extends Sequence0 {

  /** Condition on block sizes when ordered by least elements. */
  protected enum Order {
    /** Strictly decreasing. */
    DECREASING,
    /** Weakly decreasing. */
    NONINCREASING,
    /** Weakly increasing. */
    NONDECREASING,
    /** Strictly increasing. */
    INCREASING,
    /** Distinct sizes in consecutive blocks. */
    ADJACENT_DISTINCT,
    /** Strictly increasing up to a peak and strictly decreasing thereafter. */
    UNIMODAL
  }

  private final Order mOrder;
  private final List<Z[]> mRows = new ArrayList<>();
  private final List<Z[]> mDescending = new ArrayList<>();
  private int mN = -1;

  /**
   * Choose the order of the block sizes.
   * @param order condition on block sizes
   */
  protected BlockOrderPartitions(final Order order) {
    mOrder = order;
  }

  private static Z entry(final List<Z[]> rows, final int n, final int previous, final boolean ascending) {
    if (n == 0) {
      return Z.ONE;
    }
    return previous > n && ascending ? Z.ZERO : rows.get(n)[Math.min(previous, n)];
  }

  private Z[] decreasing(final List<Z[]> rows, final int n, final boolean strict) {
    final Z[] row = new Z[n + 1];
    row[0] = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final Z add = entry(rows, n - k, k - (strict ? 1 : 0), false);
      row[k] = row[k - 1].add(choose.multiply(add));
      choose = choose.multiply(n - k).divide(k);
    }
    return row;
  }

  private Z[] increasing(final int n, final boolean strict, final Z[] descending) {
    final Z[] row = new Z[n + 1];
    row[n] = descending == null ? Z.ZERO : descending[n - 1];
    Z suffix = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = n; k >= 1; --k) {
      final Z continuation = descending != null && k > n - k
        ? entry(mDescending, n - k, k - 1, false)
        : entry(mRows, n - k, k - (strict ? 0 : 1), true);
      suffix = suffix.add(choose.multiply(continuation));
      row[k - 1] = suffix.add(descending == null || k < 2 ? Z.ZERO : descending[k - 2]);
      choose = choose.multiply(k - 1).divide(n - k + 1L);
    }
    return row;
  }

  private Z[] distinct(final int n) {
    final Z[] row = new Z[n + 1];
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final Z[] prior = mRows.get(n - k);
      row[k] = choose.multiply(prior[k < prior.length ? k : 0]);
      total = total.add(row[k]);
      choose = choose.multiply(n - k).divide(k);
    }
    for (int k = 1; k <= n; ++k) {
      row[k] = total.subtract(row[k]);
    }
    row[0] = total;
    return row;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mRows.add(new Z[] {Z.ONE});
      mDescending.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    final Z[] row;
    switch (mOrder) {
      case NONINCREASING:
      case DECREASING:
        row = decreasing(mRows, mN, mOrder == Order.DECREASING);
        mRows.add(row);
        return row[mN];
      case ADJACENT_DISTINCT:
        row = distinct(mN);
        break;
      case UNIMODAL:
        final Z[] descending = decreasing(mDescending, mN, true);
        mDescending.add(descending);
        row = increasing(mN, true, descending);
        break;
      default:
        row = increasing(mN, mOrder == Order.INCREASING, null);
        break;
    }
    mRows.add(row);
    return row[0];
  }
}
