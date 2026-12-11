package irvine.oeis.base;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * Grid-crossing counts read by antidiagonals, starting at a single cell.
 * @author Gregory Morse
 */
public class GridCrossingArray extends AntidiagonalSequence {

  /**
   * Construct the sequence.
   * @param mode crossing condition
   */
  protected GridCrossingArray(final GridCrossingCounts.Mode mode) {
    super(1, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int rows, final int cols) {
        return GridCrossingCounts.count(rows, cols, mode);
      }
    });
  }
}
