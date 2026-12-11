package irvine.oeis;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts local-minimum images of sorted rectangles, read by antidiagonals.
 * @author Gregory Morse
 */
public class SortedLocalMinimumImageTable extends UpperLeftTriangle {

  private final int mAlphabet;
  private final Directions mDirections;
  private final boolean mRowsUp;
  private final boolean mColsUp;
  private final boolean mMirror;
  private final MemoryFunction2<Integer, MemorySequence> mStrips = new MemoryFunction2<>() {
    @Override
    protected MemorySequence compute(final Integer transposed, final Integer width) {
      return MemorySequence.cachedSequence(transposed == 0
        ? new SortedLocalMinimumImageSequence(width, mAlphabet, mDirections, mRowsUp, mColsUp, mMirror)
        : new SortedLocalMinimumImageSequence(width, mAlphabet, mDirections.transpose(), mColsUp, mRowsUp, mMirror));
    }
  };

  /**
   * Count rectangles with both dimensions starting at one.
   * @param alphabet number of ordered colors
   * @param dirs neighbor directions
   * @param rowsUp whether rows are lexicographically nondecreasing
   * @param colsUp whether columns are lexicographically nondecreasing
   * @param mirror reflect the neighborhood left-to-right
   */
  protected SortedLocalMinimumImageTable(final int alphabet, final Directions dirs,
                                         final boolean rowsUp, final boolean colsUp, final boolean mirror) {
    super(1);
    mAlphabet = alphabet;
    mDirections = dirs;
    mRowsUp = rowsUp;
    mColsUp = colsUp;
    mMirror = mirror;
    hasRAM(true);
  }

  /**
   * Count images of a single rectangle.
   * @param rows number of rows
   * @param cols number of columns
   * @param alphabet number of ordered colors
   * @param dirs neighbor directions
   * @param rowsUp whether rows are lexicographically nondecreasing
   * @param colsUp whether columns are lexicographically nondecreasing
   * @param mirror reflect the neighborhood left-to-right
   * @return the number of images
   */
  public static Z count(final int rows, final int cols, final int alphabet, final Directions dirs,
                        final boolean rowsUp, final boolean colsUp, final boolean mirror) {
    if (rows < cols) {
      return count(cols, rows, alphabet, dirs.transpose(), colsUp, rowsUp, mirror);
    }
    return new SortedLocalMinimumImageSequence(cols, alphabet, dirs, rowsUp, colsUp, mirror).skip(rows - 1L).next();
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    return mStrips.get(rows < cols ? 1 : 0, Math.min(rows, cols)).a(Math.max(rows, cols) - 1);
  }
}
