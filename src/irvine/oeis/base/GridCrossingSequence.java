package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Grid-crossing counts with one of the dimensions fixed.
 * @author Gregory Morse
 */
public class GridCrossingSequence extends AbstractSequence {
  private final int mFixed;
  private final boolean mFixedRows;
  private final GridCrossingCounts.Mode mMode;
  private final boolean mHalf;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first variable dimension
   * @param fixed fixed dimension
   * @param fixedRows true if the number of rows is fixed
   * @param mode crossing condition
   * @param half true to identify a configuration with its color complement
   */
  protected GridCrossingSequence(final int offset, final int fixed, final boolean fixedRows,
                                  final GridCrossingCounts.Mode mode, final boolean half) {
    super(offset);
    mN = offset - 1;
    mFixed = fixed;
    mFixedRows = fixedRows;
    mMode = mode;
    mHalf = half;
  }

  @Override
  public Z next() {
    ++mN;
    final Z count = GridCrossingCounts.count(mFixedRows ? mFixed : mN, mFixedRows ? mN : mFixed, mMode);
    return mHalf ? count.divide2() : count;
  }
}
