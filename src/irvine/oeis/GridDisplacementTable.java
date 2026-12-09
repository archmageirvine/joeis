package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Antidiagonals of the rectangular grid-displacement permutation counts.
 * @author Gregory Morse
 */
public class GridDisplacementTable extends UpperLeftTriangle {

  private final int mRowAdd;
  private final int mColumnAdd;
  private final int[][] mMoves;

  /**
   * Count grid permutations by the two shifted dimensions.
   * @param offset sequence offset
   * @param rowAdd increment to the row index
   * @param columnAdd increment to the column index
   * @param moves allowed displacements
   */
  protected GridDisplacementTable(final int offset, final int rowAdd, final int columnAdd, final int[]... moves) {
    super(offset, 1, 1, -1);
    mRowAdd = rowAdd;
    mColumnAdd = columnAdd;
    mMoves = moves;
  }

  @Override
  public Z matrixElement(final int row, final int column) {
    return GridComponentPermanent.count(row + mRowAdd, column + mColumnAdd, mMoves);
  }
}
