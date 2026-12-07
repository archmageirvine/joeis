package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Counts distinct-part partitions with prescribed parity or monotonicity of the gaps.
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

  private final Gaps mGaps;
  private Z[] mTerms = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param gaps restriction on the consecutive differences
   */
  public PartitionGapSequence(final Gaps gaps) {
    mGaps = gaps;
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

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(2, mTerms.length));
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
