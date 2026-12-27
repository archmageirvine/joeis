package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Rectangular partial sums of an array read by antidiagonals.
 * @author Gregory Morse
 */
public class AccumulationArray extends AbstractSequence {

  private final Sequence mSeq;
  private final List<Z> mRows = new ArrayList<>();
  private final List<Z> mColumns = new ArrayList<>();
  private int mRow = 0;

  /**
   * Construct the accumulation array.
   * @param offset first sequence index
   * @param seq underlying array read by antidiagonals
   */
  public AccumulationArray(final int offset, final Sequence seq) {
    super(offset);
    mSeq = seq;
  }

  @Override
  public Z next() {
    final Z term = mSeq.next();
    if (term == null) {
      return null;
    }
    if (mRow == mRows.size()) {
      mRows.add(Z.ZERO);
      mColumns.add(Z.ZERO);
      mRow = 0;
    }
    final int col = mRows.size() - 1 - mRow;
    final Z rowSum = mRows.get(mRow).add(term);
    mRows.set(mRow++, rowSum);
    final Z sum = mColumns.get(col).add(rowSum);
    mColumns.set(col, sum);
    return sum;
  }
}
