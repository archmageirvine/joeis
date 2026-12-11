package irvine.oeis.base;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts complete Motzkin and Schroeder paths by area.
 * @author Gregory Morse
 */
public class PathAreaTriangle extends Sequence0 {

  /** Which area statistic to count. */
  public enum Weight {
    /** Area below the entire path. */
    AREA,
    /** Area below the level steps. */
    LEVEL_AREA,
    /** Area below the path less the number of up-steps. */
    AREA_MINUS_UP
  }

  private final int mHorizontalLength;
  private final boolean mPeakless;
  private final Weight mWeight;
  private final IntUnaryOperator mLastColumn;
  private Z[][][] mLayer = {{{Z.ONE}}};
  private Z[][][] mEarlier = {};
  private Z[] mRow = {};
  private int mN = 0;
  private int mX = 0;
  private int mK = 0;
  private int mWidth = 0;

  /**
   * Construct the distribution.
   * @param horizontalLength width of a horizontal step
   * @param peakless whether consecutive UD is prohibited
   * @param weight area statistic
   * @param lastColumn rule for the last column of row n
   */
  protected PathAreaTriangle(final int horizontalLength, final boolean peakless, final Weight weight,
                             final IntUnaryOperator lastColumn) {
    mHorizontalLength = horizontalLength;
    mPeakless = peakless;
    mWeight = weight;
    mLastColumn = lastColumn;
  }

  private static void shift(final Z[][] target, final int h, final Z[] source, final int shift) {
    Z[] row = target[h];
    if (row == null) {
      row = new Z[source.length + shift];
      target[h] = row;
    } else if (row.length < source.length + shift) {
      row = Arrays.copyOf(row, source.length + shift);
      target[h] = row;
    }
    for (int j = 0; j < source.length; ++j) {
      final Z value = source[j];
      if (value != null) {
        final int k = j + shift;
        row[k] = row[k] == null ? value : row[k].add(value);
      }
    }
  }

  private void advance() {
    final Z[][][] next = new Z[mPeakless ? 2 : 1][mX + 2][];
    // At a vertical step use its starting height. The difference from
    // integrating the linear segment telescopes to zero. For AREA_MINUS_UP
    // subtract on the down-steps instead: their number is the same at return.
    for (int last = 0; last < mLayer.length; ++last) {
      for (int h = 0; h < mLayer[last].length; ++h) {
        final Z[] row = mLayer[last][h];
        if (row != null) {
          shift(next[mPeakless ? 1 : 0], h + 1, row, mWeight == Weight.LEVEL_AREA ? 0 : h);
          if (h > 0 && last == 0) {
            final int charge = mWeight == Weight.LEVEL_AREA ? 0 : h - (mWeight == Weight.AREA_MINUS_UP ? 1 : 0);
            shift(next[0], h - 1, row, charge);
          }
        }
      }
    }
    final Z[][][] horizontal = mHorizontalLength == 1 ? mLayer : mEarlier;
    for (final Z[][] part : horizontal) {
      for (int h = 0; h < part.length; ++h) {
        if (part[h] != null) {
          shift(next[0], h, part[h], mHorizontalLength * h);
        }
      }
    }
    if (mHorizontalLength > 1) {
      mEarlier = mLayer;
    }
    mLayer = next;
    ++mX;
  }

  @Override
  public Z next() {
    if (mK == mWidth) {
      final int n = mN++;
      while (mX < mHorizontalLength * n) {
        advance();
      }
      mRow = mLayer[0][0];
      mWidth = mLastColumn.applyAsInt(n) + 1;
      mK = 0;
    }
    final int k = mK++;
    return k >= mRow.length || mRow[k] == null ? Z.ZERO : mRow[k];
  }
}
