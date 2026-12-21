package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Read by rows the columns 0, 1, 2, ... starting at the specified rows.
 * @author Gregory Morse
 */
public class ShiftedColumns extends AbstractSequence {

  private final Sequence mStarts;
  private final List<Z> mColumns = new ArrayList<>();
  private Z mN = Z.ZERO;
  private int mK = 0;

  /**
   * Construct the array.
   * @param offset sequence offset
   * @param starts increasing positive row numbers
   */
  protected ShiftedColumns(final int offset, final Sequence starts) {
    super(offset);
    mStarts = starts;
  }

  @Override
  public Z next() {
    while (true) {
      if (mK == mColumns.size()) {
        mColumns.add(mStarts.next());
      }
      if (mColumns.get(mK).compareTo(mN) <= 0) {
        return mN.subtract(mColumns.get(mK++));
      }
      mN = mN.add(1);
      mK = 0;
    }
  }
}
