package irvine.oeis.triangle;

import irvine.math.z.Z;

/**
 * Permutations of a triangular grid in which each cell stays put or moves to a neighbor.
 * @author Gregory Morse
 */
public class TriangularGridPermutations extends UpperLeftTriangle {

  /** Statistic bounded by the column index minus one. */
  protected enum Rule {
    /** Count fixed points. */
    FIXED_POINTS,
    /** Count fixed points and forbid transpositions. */
    NO_TRANSPOSITIONS,
    /** Count transpositions. */
    TRANSPOSITIONS
  }

  private final Rule mRule;

  /**
   * Construct the array.
   * @param rule restriction on short cycles
   */
  protected TriangularGridPermutations(final Rule rule) {
    super(1);
    mRule = rule;
  }

  private static void add(final Z[] row, final int state, final Z count) {
    row[state] = row[state] == null ? count : row[state].add(count);
  }

  private void advance(final Z[][] next, final int j, final int mask, final int neighbors, final Z count) {
    // Each pending vertex has one bit for an incoming edge and one for an
    // outgoing edge. The current vertex needs exactly one of each.
    final int rest = mask >>> 2;
    if ((mask & 3) == 0) {
      final int fixed = mRule == Rule.TRANSPOSITIONS ? j : j + 1;
      if (fixed < next.length) {
        add(next[fixed], rest, count);
      }
    }
    // A bit in position zero denotes an edge already supplied from the past.
    final int sources = (mask & 1) != 0 ? 1 : neighbors & ~(mask >>> 1);
    final int targets = (mask & 2) != 0 ? 1 : neighbors & ~mask;
    for (int s = sources; s != 0; s &= s - 1) {
      final int from = Integer.lowestOneBit(s);
      for (int t = targets; t != 0; t &= t - 1) {
        final int to = Integer.lowestOneBit(t);
        final boolean pair = from == to && from != 1;
        if (!pair || mRule != Rule.NO_TRANSPOSITIONS) {
          final int cycles = pair && mRule == Rule.TRANSPOSITIONS ? j + 1 : j;
          if (cycles < next.length) {
            add(next[cycles], rest | (from >>> 1) | (to >>> 2), count);
          }
        }
      }
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n > 15) {
      throw new UnsupportedOperationException();
    }
    final int size = Math.min(k, 1 + n * (n + 1) / 2);
    Z[][] counts = new Z[size][1];
    counts[0][0] = Z.ONE;
    for (int r = 1; r <= n; ++r) {
      for (int c = 1; c <= r; ++c) {
        // Later neighbors are one cell to the right, and r and r+1 cells ahead below.
        final int neighbors = (c < r ? 4 : 0) | (r < n ? 5 << (2 * r) : 0);
        final Z[][] next = new Z[size][1 << (2 * (r == n ? r - c : r + 1))];
        for (int j = 0; j < size; ++j) {
          final Z[] row = counts[j];
          for (int mask = 0; mask < row.length; ++mask) {
            if (row[mask] != null) {
              advance(next, j, mask, neighbors, row[mask]);
            }
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Z[] row : counts) {
      if (row[0] != null) {
        total = total.add(row[0]);
      }
    }
    return total;
  }
}
