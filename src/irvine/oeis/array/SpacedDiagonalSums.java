package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.DiagonalStatistic;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Compare the two diagonal sums in each three-by-three block.
 * @author Gregory Morse
 */
public class SpacedDiagonalSums extends UpperLeftTriangle {

  private final BlockConstraintArray mBlocks;

  /**
   * Count arrays of size (n+2) by (k+2).
   * @param q number of symbols
   * @param unequal require unequal sums instead of a weakly larger main diagonal
   */
  public SpacedDiagonalSums(final int q, final boolean unequal) {
    super(1);
    hasRAM(true);
    mBlocks = unequal
      ? new BlockConstraintArray(1, 1, 1, q, BlockConstraintArray.Rule.STRESS_GT, false, true, 0)
      : new BlockConstraintArray(1, 1, 1, q, DiagonalStatistic.SUM, DiagonalStatistic.SUM, true, true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // The center cancels. The four corners have identical row and column
    // parities, leaving four independent arrays with adjacent 2 by 2 blocks.
    Z count = Z.ONE;
    for (int i = 0; i < 2; ++i) {
      for (int j = 0; j < 2; ++j) {
        count = count.multiply(mBlocks.matrixElement((n + 2 + i) / 2, (k + 2 + j) / 2));
      }
    }
    return count;
  }
}
