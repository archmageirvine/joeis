package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * An irregular triangle with nondecreasing row lengths and identical columns.
 * @author Gregory Morse
 */
public class RepeatedColumns extends AbstractSequence {

  private final Sequence mLengths;
  private final Sequence mColumn;
  private final List<Long> mWidths = new ArrayList<>();
  private final List<Z> mValues = new ArrayList<>();
  private long mWidth = 0;
  private long mK = 0;
  private int mStart = 0;

  /**
   * Construct the triangle.
   * @param offset sequence offset
   * @param lengths positive, nondecreasing row lengths
   * @param column sequence in each column
   */
  protected RepeatedColumns(final int offset, final Sequence lengths, final Sequence column) {
    super(offset);
    mLengths = lengths;
    mColumn = column;
  }

  @Override
  public Z next() {
    if (mK == mWidth) {
      mWidth = mLengths.next().longValueExact();
      mWidths.add(mWidth);
      mValues.add(mColumn.next());
      mK = 0;
      mStart = 0;
    }
    // Locate the first row containing this column.
    while (mWidths.get(mStart) <= mK) {
      ++mStart;
    }
    ++mK;
    return mValues.get(mValues.size() - 1 - mStart);
  }
}
