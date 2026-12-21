package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A290383 Number of set partitions of [n] such that the smallest element of each block is odd.
 * @author Gregory Morse
 */
public class A290383 extends Sequence0 {

  private final boolean mOrdered;
  private Z[] mRow = {Z.ONE};
  private int mN = -1;

  protected A290383(final boolean ordered) {
    mOrdered = ordered;
  }

  /** Construct the sequence. */
  public A290383() {
    this(false);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] row = new Z[(mN + 1) / 2 + 1];
    row[0] = Z.ZERO;
    Z sum = Z.ZERO;
    for (int k = 1; k < row.length; ++k) {
      // Only odd minima can start a block, with k insertion positions if ordered.
      final Z newBlock = (mN & 1) == 0 ? Z.ZERO : mRow[k - 1].multiply(mOrdered ? k : 1);
      row[k] = k < mRow.length ? mRow[k].multiply(k).add(newBlock) : newBlock;
      sum = sum.add(row[k]);
    }
    mRow = row;
    return sum;
  }
}
