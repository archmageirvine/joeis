package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.a056.A056971;

/**
 * Distribution of inversions between ancestors and descendants of a binary heap.
 * @author Gregory Morse
 */
public class HeapInversions extends Sequence0 {

  private final A056971 mHeaps = new A056971();
  private final Function<Z[], Z> mSelect;
  private int mN = 0;
  private int mK = 0;
  private Z[] mRow = new Z[0];

  /** Construct the full triangle. */
  public HeapInversions() {
    this(null);
  }

  /**
   * Select one value from each row.
   * @param select row function
   */
  public HeapInversions(final Function<Z[], Z> select) {
    mSelect = select;
  }

  /**
   * Extract a column, with zero outside the triangle.
   * @param k column number
   */
  public HeapInversions(final int k) {
    this(row -> k < row.length ? row[k] : Z.ZERO);
  }

  private Z[] row(final int n) {
    // At a vertex of subtree size s, each root rank leaves the same number
    // of ways to split the remaining labels. Its factor is 1 + q + ... + q^(s-1).
    final int[] size = new int[n + 1];
    Z[] counts = {mHeaps.a(n)};
    for (int i = n; i > 0; --i) {
      final int s = ++size[i];
      size[i / 2] += s;
      if (s > 1) {
        final Z[] next = new Z[counts.length + s - 1];
        Z sum = Z.ZERO;
        for (int k = 0; k < next.length; ++k) {
          if (k < counts.length) {
            sum = sum.add(counts[k]);
          }
          if (k >= s) {
            sum = sum.subtract(counts[k - s]);
          }
          next[k] = sum;
        }
        counts = next;
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mSelect != null) {
      return mSelect.apply(row(mN++));
    }
    if (mK == mRow.length) {
      mRow = row(mN++);
      mK = 0;
    }
    return mRow[mK++];
  }
}
