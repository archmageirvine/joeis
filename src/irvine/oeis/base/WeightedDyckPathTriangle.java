package irvine.oeis.base;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Dyck paths by additive step weight. Store a polynomial in the weight at
 * each height and signed run length, merging runs beyond the relevant length.
 * @author Gregory Morse
 */
public abstract class WeightedDyckPathTriangle extends AbstractSequence {

  /** Weight of a step from (x, y), given the previous signed run length. */
  @FunctionalInterface
  protected interface Weight {
    int weight(int x, int y, int run, int step);
  }

  private final int mCap;
  private final Weight mWeight;
  private final IntUnaryOperator mLastColumn;
  private Z[][][] mLayer;
  private int mX = 0;
  private int mN;
  private Z[] mRow = {};
  private int mK = 0;

  /**
   * Construct the distribution.
   * @param offset sequence offset
   * @param first first semilength
   * @param cap run length at which the weight stops distinguishing longer runs
   * @param lastColumn final column of each row
   * @param weight contribution of a step
   */
  protected WeightedDyckPathTriangle(final int offset, final int first, final int cap, final IntUnaryOperator lastColumn, final Weight weight) {
    super(offset);
    mN = first - 1;
    mCap = cap;
    mWeight = weight;
    mLastColumn = lastColumn;
    mLayer = new Z[1][2 * cap + 1][];
    mLayer[0][cap] = new Z[] {Z.ONE};
  }

  private void move(final Z[][] target, final int h, final int run, final int step, final Z[] counts) {
    final int shift = mWeight.weight(mX, h, run, step);
    final int next = mCap + step * (run * step > 0 ? Math.min(mCap, Math.abs(run) + 1) : 1);
    Z[] dest = target[next];
    if (dest == null) {
      dest = new Z[counts.length + shift];
    } else if (dest.length < counts.length + shift) {
      dest = Arrays.copyOf(dest, counts.length + shift);
    }
    for (int k = 0; k < counts.length; ++k) {
      if (counts[k] != null) {
        dest[k + shift] = dest[k + shift] == null ? counts[k] : dest[k + shift].add(counts[k]);
      }
    }
    target[next] = dest;
  }

  private void advance() {
    final Z[][][] next = new Z[mX + 2][2 * mCap + 1][];
    for (int h = mX & 1; h <= mX; h += 2) {
      for (int r = -mCap; r <= mCap; ++r) {
        final Z[] counts = mLayer[h][r + mCap];
        if (counts != null) {
          move(next[h + 1], h, r, 1, counts);
          if (h > 0) {
            move(next[h - 1], h, r, -1, counts);
          }
        }
      }
    }
    mLayer = next;
    ++mX;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      while (mX < 2 * mN) {
        advance();
      }
      mRow = new Z[mLastColumn.applyAsInt(mN) + 1];
      Arrays.fill(mRow, Z.ZERO);
      for (final Z[] counts : mLayer[0]) {
        if (counts != null) {
          for (int k = 0; k < counts.length; ++k) {
            if (counts[k] != null) {
              mRow[k] = mRow[k].add(counts[k]);
            }
          }
        }
      }
      mK = 0;
    }
    return mRow[mK++];
  }
}
