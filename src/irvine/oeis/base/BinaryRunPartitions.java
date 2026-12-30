package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Pairs of partitions of run lengths for the two symbols of a binary word.
 * @author Gregory Morse
 */
public class BinaryRunPartitions extends Sequence0 {

  private final List<Z[]> mRows = new ArrayList<>();
  private final boolean mOrdered;
  private final boolean mBoth;

  /**
   * Construct the counter.
   * @param ordered order the distinct lengths of each symbol, otherwise allow repeated lengths without ordering
   * @param both include both initial symbols in the ordered case
   */
  protected BinaryRunPartitions(final boolean ordered, final boolean both) {
    mOrdered = ordered;
    mBoth = both;
  }

  private Z get(final int n, final int r) {
    return n < 0 || r >= mRows.get(n).length ? Z.ZERO : mRows.get(n)[r];
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (n == 0) {
      mRows.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    final Z[] row = new Z[mOrdered ? Functions.SQRT.i(4L * n + 1) : n + 1];
    row[0] = Z.ZERO;
    Z sum = Z.ZERO;
    for (int r = 1; r < row.length; ++r) {
      // The next run adds part k to one symbol's distinct partition
      // or part 1 to an unrestricted partition, then a multiple of k.
      final int k = (r + 1) / 2;
      final Z value = get(n - k, r).add(mOrdered ? get(n - k, r - 1).multiply(k) : get(n - 1, r - 1));
      row[r] = value;
      sum = sum.add(!mOrdered && (r & 1) != 0 ? value.multiply2() : value);
    }
    mRows.add(row);
    return mOrdered && mBoth ? sum.multiply2() : sum;
  }
}
