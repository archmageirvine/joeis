package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * An irregular table read by rows, with each row sorted in ascending order.
 * @author Gregory Morse
 */
public abstract class SortedRows extends AbstractSequence {

  private final List<Z> mRow = new ArrayList<>();
  private int mN;
  private int mPos = 0;

  /**
   * Construct the table.
   * @param offset first row and first index
   */
  protected SortedRows(final int offset) {
    super(offset);
    mN = offset;
  }

  /**
   * Fill one row, in any order.
   * @param n row index
   * @param row initially empty list of entries
   */
  protected abstract void row(int n, List<Z> row);

  @Override
  public Z next() {
    while (mPos == mRow.size()) {
      mRow.clear();
      row(mN++, mRow);
      mRow.sort(null);
      mPos = 0;
    }
    return mRow.get(mPos++);
  }
}
