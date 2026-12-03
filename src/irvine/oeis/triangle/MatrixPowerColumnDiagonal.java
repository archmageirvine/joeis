package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Successive powers of a unit triangle, reading successive entries of a fixed column.
 * @author Gregory Morse
 */
public class MatrixPowerColumnDiagonal extends AbstractSequence {

  private final MatrixPowerColumn mColumn;
  private final int mInitialPower;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param triangle base matrix
   * @param column column to read
   * @param initialPower first exponent
   */
  protected MatrixPowerColumnDiagonal(final int offset, final Triangle triangle, final int column, final int initialPower) {
    super(offset);
    mColumn = new MatrixPowerColumn(triangle, column);
    mInitialPower = initialPower;
  }

  @Override
  public Z next() {
    ++mN;
    return mColumn.get(mN, mN + (long) mInitialPower);
  }
}
