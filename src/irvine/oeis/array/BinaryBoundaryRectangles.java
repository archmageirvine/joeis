package irvine.oeis.array;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Binary boundary counts for squares or rectangles read by antidiagonals.
 * @author Gregory Morse
 */
public class BinaryBoundaryRectangles extends AbstractSequence {

  private final Map<Integer, BinaryBoundary> mStrips = new HashMap<>();
  private final boolean mSquares;
  private final int mExcess;
  private final boolean mVertical;
  private final boolean mDiagonal;
  private final boolean mAntidiagonal;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence, always including horizontal edges.
   * @param squares true for squares only
   * @param excess required excess of zeros over ones
   * @param vertical include vertical edges
   * @param diagonal include diagonal edges
   * @param antidiagonal include antidiagonal edges
   */
  protected BinaryBoundaryRectangles(final boolean squares, final int excess, final boolean vertical, final boolean diagonal, final boolean antidiagonal) {
    super(1);
    mSquares = squares;
    mExcess = excess;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
  }

  @Override
  public Z next() {
    if (mSquares) {
      mK = ++mN;
    } else if (mK <= 1) {
      mK = mN + 1;
      mN = 1;
    } else {
      ++mN;
      --mK;
    }
    final int width = Math.min(mN, mK);
    if (width > 15) {
      throw new UnsupportedOperationException();
    }
    final boolean transpose = mN < mK;
    final int key = transpose ? -width : width;
    BinaryBoundary strip = mStrips.get(key);
    if (strip == null) {
      strip = new BinaryBoundary(width, mExcess, !transpose || mVertical, transpose || mVertical, mDiagonal, mAntidiagonal);
      strip.skip(Math.max(mN, mK) - 1);
      if (!mSquares) {
        mStrips.put(key, strip);
      }
    }
    return strip.next();
  }
}
