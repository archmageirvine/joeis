package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.DirectArray;

/**
 * A262495 Number T(n,k) of partitions of n into parts of exactly k sorts which are introduced in ascending order such that sorts of adjacent parts are different; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * ascending order such that sorts of adjacent parts are different; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n,
 * read by rows.
 * @author Gregory Morse
 */
public class A262495 extends AbstractSequence implements DirectArray {
  private final A008284 mPartitions = new A008284();
  private final int mFixedColumn;
  private long mRow;
  private long mCol = -1;

  /** Construct the sequence. */
  public A262495() {
    this(0, -1);
  }

  /**
   * Construct a fixed column.
   * @param offset first index
   * @param column number of sorts
   */
  protected A262495(final int offset, final int column) {
    super(offset);
    mRow = column < 0 ? 0 : offset - 1L;
    mFixedColumn = column;
  }

  @Override
  public Z a(final long n, final long k) {
    if (n == 0 && k == 0) {
      return Z.ONE;
    }
    if (k <= 0 || k > n) {
      return Z.ZERO;
    }
    // A partition with j parts has S(j-1,k-1) proper colorings with
    // colors labeled by first occurrence, by the chromatic polynomial of a path.
    Z sum = Z.ZERO;
    for (long j = k; j <= n; ++j) {
      sum = sum.add(mPartitions.a(n, j).multiply(Functions.STIRLING2.z(j - 1, k - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mFixedColumn >= 0) {
      return a(++mRow, mFixedColumn);
    }
    if (++mCol > mRow) {
      ++mRow;
      mCol = 0;
    }
    return a(mRow, mCol);
  }
}
