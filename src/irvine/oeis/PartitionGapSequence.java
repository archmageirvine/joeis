package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts partitions subject to local conditions on consecutive gaps.
 * @author Gregory Morse
 */
public class PartitionGapSequence extends Sequence0 {
  /** Restrictions on successive gaps, read from smallest to largest part. */
  public enum Gaps {
    /** Odd gaps. */
    ODD,
    /** Even gaps. */
    EVEN,
    /** Nondecreasing gaps. */
    INCREASING,
    /** Strictly increasing gaps. */
    STRICTLY_INCREASING,
    /** Strictly increasing gaps, all exceeding the smallest part. */
    INCREASING_ABOVE_FIRST,
    /** Nonincreasing gaps. */
    DECREASING,
    /** Strictly decreasing gaps. */
    STRICTLY_DECREASING,
    /** Strictly decreasing gaps, all smaller than the smallest part. */
    DECREASING_BELOW_FIRST,
    /** Nonincreasing gaps bounded above by the smallest part. */
    DECREASING_AT_MOST_FIRST
  }

  /** Order of the nonnegative differences, from largest part to smallest. */
  public enum Order {
    /** Equal successive differences are forbidden. */
    UNEQUAL,
    /** Weakly increasing differences. */
    NONDECREASING,
    /** Strictly increasing differences. */
    INCREASING,
    /** Weakly decreasing differences. */
    NONINCREASING,
    /** Strictly decreasing differences. */
    DECREASING
  }

  private final Gaps mGaps;
  private final Order mOrder;
  private final boolean mTerminal;
  private Z[] mTerms = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param gaps restriction on the consecutive differences
   */
  public PartitionGapSequence(final Gaps gaps) {
    mGaps = gaps;
    mOrder = null;
    mTerminal = false;
  }

  /**
   * Construct the sequence.
   * @param order order of successive differences
   * @param terminal include the smallest part in the increasing comparison,
   *                 or the smallest part minus one in the decreasing comparison
   */
  public PartitionGapSequence(final Order order, final boolean terminal) {
    if (terminal && (order == Order.UNEQUAL || order == Order.DECREASING)) {
      throw new IllegalArgumentException();
    }
    mGaps = null;
    mOrder = order;
    mTerminal = terminal;
  }

  private static long triangular(final long n) {
    return n * (n + 1) / 2;
  }

  private long minimum(final long parts) {
    final long triangle = triangular(parts);
    switch (mGaps) {
      case ODD:
      case INCREASING:
      case DECREASING:
      case DECREASING_AT_MOST_FIRST:
        return triangle;
      case EVEN:
        return parts * parts;
      case STRICTLY_INCREASING:
        return triangle + parts * (parts - 1) * (parts - 2) / 6;
      case INCREASING_ABOVE_FIRST:
        return parts * (parts + 1) * (parts + 2) / 6;
      case STRICTLY_DECREASING:
        return parts + (parts - 1) * parts * (2 * parts - 1) / 6;
      default:
        return parts * (parts + 1) * (2 * parts + 1) / 6;
    }
  }

  private boolean sharedPrefix() {
    return mGaps == Gaps.ODD || mGaps == Gaps.EVEN || mGaps == Gaps.INCREASING
      || mGaps == Gaps.STRICTLY_INCREASING || mGaps == Gaps.INCREASING_ABOVE_FIRST;
  }

  private int gapWeight(final int parts, final int gap) {
    switch (mGaps) {
      case ODD:
      case EVEN:
        return 2 * gap;
      case INCREASING:
      case STRICTLY_INCREASING:
      case INCREASING_ABOVE_FIRST:
        return (int) triangular(gap);
      case DECREASING_BELOW_FIRST:
      case DECREASING_AT_MOST_FIRST:
        return Math.toIntExact(parts + (long) gap * (2L * parts - gap - 1) / 2);
      default:
        return Math.toIntExact(gap * (2L * parts - gap - 1) / 2);
    }
  }

  private static void addPart(final Z[] row, final int size, final int bound) {
    for (int i = size; i < bound; ++i) {
      row[i] = row[i].add(row[i - size]);
    }
  }

  private static Z[] zeros(final int size) {
    final Z[] counts = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    return counts;
  }

  private Z[] monotone(final int limit) {
    final Z[] result = zeros(limit + 1);
    result[0] = Z.ONE;
    final boolean increasing = mOrder == Order.INCREASING || mOrder == Order.NONDECREASING;
    final boolean strict = mOrder == Order.INCREASING || mOrder == Order.DECREASING;
    for (int length = 1; length <= limit; ++length) {
      final long t = mTerminal ? length : length - 1;
      long shift = increasing && mTerminal ? 0 : length;
      if (strict) {
        shift += t * (t + 1) * (t - 1) / (increasing ? 3 : 6);
      }
      if (shift > limit) {
        break;
      }
      final Z[] counts = zeros(limit - (int) shift + 1);
      counts[0] = Z.ONE;
      if (!mTerminal) {
        addPart(counts, length, counts.length);
      }
      // Express ordered differences by their independent unit increments.
      // Each increment raises a suffix or a prefix of the differences.
      for (long j = 1; j <= t; ++j) {
        final long cost = increasing ? j * (2 * t - j + 1) / 2 : j * (j + 1) / 2;
        if (cost >= counts.length) {
          break;
        }
        addPart(counts, (int) cost, counts.length);
      }
      // An increasing string ending in zero is identically zero, so
      // discard weight zero instead of counting further empty partitions.
      for (int j = Math.max(1, (int) shift); j <= limit; ++j) {
        result[j] = result[j].add(counts[j - (int) shift]);
      }
    }
    return result;
  }

  private static Z[] antiRuns(final int limit) {
    final Z[] result = zeros(limit + 1);
    result[0] = Z.ONE;
    Z[] total = result.clone();
    Z[][] previous = new Z[0][];
    for (int k = 1; k <= limit; ++k) {
      // The final (positive) gap is the smallest part and is not compared.
      final Z[] end = zeros(limit + 1);
      for (int j = k; j <= limit; ++j) {
        end[j] = end[j - k].add(total[j - k]);
        result[j] = result[j].add(end[j]);
      }
      final Z[][] next = new Z[limit / k + 1][];
      final Z[] nextTotal = zeros(limit + 1);
      boolean nonzero = false;
      for (int gap = 0; gap < next.length; ++gap) {
        final int shift = gap * k;
        final int lastShift = shift - gap;
        final Z[] forbidden = gap < previous.length ? previous[gap] : null;
        final Z[] row = new Z[limit + 1 - shift];
        for (int j = 0; j < row.length; ++j) {
          final int u = j - lastShift;
          row[j] = forbidden != null && u >= 0 && u < forbidden.length ? total[j].subtract(forbidden[u]) : total[j];
          nextTotal[j + shift] = nextTotal[j + shift].add(row[j]);
          nonzero |= !row[j].isZero();
        }
        next[gap] = row;
      }
      if (!nonzero) {
        break;
      }
      previous = next;
      total = nextTotal;
    }
    return result;
  }

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(2, mTerms.length));
    if (mOrder != null) {
      mTerms = mOrder == Order.UNEQUAL ? antiRuns(size - 1) : monotone(size - 1);
      return;
    }
    final Z[] counts = new Z[size];
    final Z[] row = new Z[size];
    final Z[] prefix = new Z[size];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(prefix, Z.ZERO);
    counts[0] = Z.ONE;
    prefix[0] = Z.ONE;
    // Write the smallest part and the gaps as their minimum values plus
    // independent nonnegative increments. Each increment adds its weight
    // to the total; a geometric factor accounts for all its repetitions.
    final boolean usePrefix = sharedPrefix();
    for (int m = 1; minimum(m) < size; ++m) {
      final int shift = (int) minimum(m);
      final int bound = size - shift;
      if (usePrefix) {
        System.arraycopy(prefix, 0, row, 0, bound);
      } else {
        Arrays.fill(row, 0, bound, Z.ZERO);
        row[0] = Z.ONE;
        for (int j = 1; j < m; ++j) {
          addPart(row, gapWeight(m, j), bound);
        }
      }
      addPart(row, mGaps == Gaps.INCREASING_ABOVE_FIRST ? (int) triangular(m) : m, bound);
      for (int n = 0; n < bound; ++n) {
        counts[n + shift] = counts[n + shift].add(row[n]);
      }
      if (usePrefix) {
        addPart(prefix, gapWeight(m, m), bound);
      }
    }
    mTerms = counts;
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      extend();
    }
    return mTerms[mN];
  }
}
