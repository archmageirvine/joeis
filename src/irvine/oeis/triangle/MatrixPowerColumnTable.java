package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;

/**
 * Antidiagonals of a table of successive matrix powers, restricted to one column.
 * @author Gregory Morse
 */
public class MatrixPowerColumnTable extends AntidiagonalSequence {

  /**
   * Construct the table.
   * @param triangle base matrix
   * @param column the column to read
   * @param initialPower exponent associated with the first column of the table
   * @param transpose whether the exponents instead run along the rows of the table
   */
  protected MatrixPowerColumnTable(final Triangle triangle, final int column, final int initialPower, final boolean transpose) {
    super(new MemoryFunctionInt2<Z>() {
      private final MatrixPowerColumn mColumn = new MatrixPowerColumn(triangle, column);

      @Override
      protected Z compute(final int n, final int k) {
        return transpose ? mColumn.get(k, n + (long) initialPower) : mColumn.get(n, k + (long) initialPower);
      }
    });
  }
}
