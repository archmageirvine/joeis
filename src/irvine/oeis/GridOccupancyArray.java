package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangular occupancy arrays by height and width.
 * @author Gregory Morse
 */
public class GridOccupancyArray extends UpperLeftTriangle {

  /** Horizontal and vertical moves. */
  protected static final int ORTHOGONAL = GridOccupancies.HORIZONTAL | GridOccupancies.VERTICAL;
  /** Horizontal and antidiagonal moves. */
  protected static final int SKEW = GridOccupancies.HORIZONTAL | GridOccupancies.ANTIDIAGONAL;
  /** Horizontal and both diagonal directions. */
  protected static final int SLANTED = SKEW | GridOccupancies.DIAGONAL;
  /** Horizontal, vertical and antidiagonal moves. */
  protected static final int TRIANGULAR = ORTHOGONAL | GridOccupancies.ANTIDIAGONAL;
  /** All eight directions. */
  protected static final int KING = GridOccupancies.KING;
  /** Permit a piece to stay in its cell. */
  protected static final int STAY = GridOccupancies.STAY;

  private final int mMoves;
  private final int mMax;
  private final boolean mEven;

  /**
   * Construct the array.
   * @param moves allowed moves
   * @param max maximum cell occupancy
   * @param even require even occupancy
   */
  protected GridOccupancyArray(final int moves, final int max, final boolean even) {
    super(1);
    mMoves = moves;
    mMax = max;
    mEven = even;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (mEven && (n & k & 1) != 0) {
      return Z.ZERO;
    }
    // Sweep along the longer axis, transposing the moves when necessary.
    final int axes = mMoves & ORTHOGONAL;
    final int moves = n < k && axes != 0 && axes != ORTHOGONAL ? mMoves ^ ORTHOGONAL : mMoves;
    return new GridOccupancies(Math.min(n, k), moves, mMax, mEven).skip(Math.max(n, k) - 1).next();
  }
}
