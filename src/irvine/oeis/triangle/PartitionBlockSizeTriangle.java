package irvine.oeis.triangle;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Total ranked block sizes of the set partitions of each row index.
 * @author Gregory Morse
 */
public class PartitionBlockSizeTriangle extends LambdaTable {

  /**
   * Construct the triangle.
   * @param increasing whether to sort the blocks by increasing size
   */
  public PartitionBlockSizeTriangle(final boolean increasing) {
    super(1, 1, n -> new Integer[] {1, n}, new RankedTotals(increasing)::get);
  }

  private static final class RankedTotals {
    private final boolean mIncreasing;
    private Z[][] mRows = {{Z.ONE}};

    private RankedTotals(final boolean increasing) {
      mIncreasing = increasing;
    }

    private Z get(final int n, final int k) {
      if (n >= mRows.length) {
        compute(Math.max(12, n + n / 4));
      }
      return mRows[n][k] == null ? Z.ZERO : mRows[n][k];
    }

    private static void add(final Z[] row, final int k, final Z value) {
      row[k] = row[k] == null ? value : row[k].add(value);
    }

    // Rank zero stores the number of set partitions, not the size of a block.
    // A group of j new blocks prepends j entries of size s to each old partition.
    private void compute(final int limit) {
      final Z[][] rows = new Z[limit + 1][];
      rows[0] = new Z[] {Z.ONE};
      for (int n = 1; n <= limit; ++n) {
        rows[n] = new Z[n + 1];
      }
      for (int p = 1; p <= limit; ++p) {
        final int s = mIncreasing ? limit + 1 - p : p;
        // Descending n leaves every smaller row unmodified for this size s.
        for (int n = limit; n >= s; --n) {
          final Z[] row = rows[n];
          Z ways = Z.ONE;
          for (int j = 1, left = n - s; left >= 0; ++j, left -= s) {
            ways = ways.multiply(Binomial.binomial(left + s, s)).divide(j);
            final Z[] smaller = rows[left];
            if (smaller[0] != null) {
              final Z number = ways.multiply(smaller[0]);
              add(row, 0, number);
              final Z size = number.multiply(s);
              for (int k = 1; k <= j; ++k) {
                add(row, k, size);
              }
              for (int k = 1; k < smaller.length && smaller[k] != null; ++k) {
                add(row, k + j, smaller[k].multiply(ways));
              }
            }
          }
        }
      }
      mRows = rows;
    }
  }
}
