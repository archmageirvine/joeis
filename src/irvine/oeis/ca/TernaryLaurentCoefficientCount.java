package irvine.oeis.ca;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts a nonzero residue in powers of a ternary radius-one neighborhood polynomial.
 * @author Gregory Morse
 */
public class TernaryLaurentCoefficientCount extends Sequence0 {

  private final int[][] mKernel;
  private final int mResidue;
  private byte[][] mBoard;

  /**
   * Construct the sequence.
   * @param neighborhood three rows of coefficients in base 3, from top to bottom
   * @param residue which nonzero residue to count
   */
  protected TernaryLaurentCoefficientCount(final int[] neighborhood, final int residue) {
    mKernel = new int[3][3];
    for (int i = 0; i < 3; ++i) {
      int row = neighborhood[i];
      for (int j = 0; j < 3; ++j) {
        mKernel[i][j] = row % 3;
        row /= 3;
      }
    }
    mResidue = residue;
  }

  @Override
  public Z next() {
    if (mBoard == null) {
      mBoard = new byte[][] {{1}};
      return Z.valueOf(mResidue == 1 ? 1 : 0);
    }
    final int side = mBoard.length;
    final byte[][] next = new byte[side + 2][side + 2];
    for (int i = 0; i < side; ++i) {
      for (int j = 0; j < side; ++j) {
        final int cell = mBoard[i][j];
        if (cell != 0) {
          for (int di = 0; di < 3; ++di) {
            for (int dj = 0; dj < 3; ++dj) {
              next[i + di][j + dj] = (byte) ((next[i + di][j + dj] + cell * mKernel[di][dj]) % 3);
            }
          }
        }
      }
    }
    mBoard = next;
    long count = 0;
    for (final byte[] row : mBoard) {
      for (final byte value : row) {
        if (value == mResidue) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
