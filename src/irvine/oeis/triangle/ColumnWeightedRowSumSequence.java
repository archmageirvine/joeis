package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Sum of k*T(n,k) over the columns in each row of a table.
 * @author Gregory Morse
 */
public class ColumnWeightedRowSumSequence extends AbstractSequence {

  private final LambdaTable mTable;
  private int mN;

  /**
   * Construct the sequence.
   * @param firstRow first row index, also used as the sequence offset
   * @param table indexed table
   */
  protected ColumnWeightedRowSumSequence(final int firstRow, final LambdaTable table) {
    super(firstRow);
    mN = firstRow - 1;
    mTable = table;
  }

  @Override
  public Z next() {
    final Integer[] range = mTable.getColumnRange(++mN);
    Z result = Z.ZERO;
    for (int k = range[0]; k <= range[1]; ++k) {
      result = result.add(mTable.a(mN, k).multiply(k));
    }
    return result;
  }
}
