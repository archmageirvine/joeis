package irvine.oeis.partition;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Flatten a prime-index statistic with a variable-length row for each input.
 * @author Gregory Morse
 */
public class PrimeIndexRows extends AbstractSequence {

  private final Sequence mSource;
  private final Function<Z, Z[]> mRowFunction;
  private Z[] mRow = {};
  private int mIndex;

  /**
   * Construct the array by rows.
   * @param offset sequence offset
   * @param source inputs indexing the rows
   * @param rowFunction function giving the entries of each row
   */
  protected PrimeIndexRows(final int offset, final Sequence source, final Function<Z, Z[]> rowFunction) {
    super(offset);
    mSource = source;
    mRowFunction = rowFunction;
  }

  @Override
  public Z next() {
    while (mIndex == mRow.length) {
      final Z value = mSource.next();
      if (value == null) {
        return null;
      }
      mRow = mRowFunction.apply(value);
      mIndex = 0;
    }
    return mRow[mIndex++];
  }
}
