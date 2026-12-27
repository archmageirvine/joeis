package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380991 a(n) = largest number of cells of a polyomino with at most n collinear cell centers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A380991 extends LambdaSequence {

  private static final class Search {

    private static final int WIDTH = 128;
    private static final int SIZE = WIDTH * WIDTH;
    private static final int[] STEP = {1, -1, WIDTH, -WIDTH};
    private final int mLimit;
    private final boolean[] mSeen = new boolean[SIZE];
    private final int[] mCells = new int[WIDTH / 2];
    private final int[] mFrontier = new int[4 * WIDTH];
    private final int[] mLine = new int[SIZE * 2];
    private final int[] mCount = new int[SIZE];
    private final int[] mRow = new int[WIDTH];
    private final int[] mCol = new int[WIDTH];
    private final int[] mSum = new int[2 * WIDTH];
    private final int[] mDiff = new int[2 * WIDTH];
    private int mStamp;
    private int mBest;

    private Search(final int limit) {
      mLimit = limit;
      // Label displacements on each line by its primitive direction,
      // identifying opposite rays. Handle axes and diagonals separately.
      for (int dy = 1; dy * limit < mCells.length; ++dy) {
        for (int dx = 1; dx * limit < mCells.length; ++dx) {
          if (dx != dy && mLine[SIZE + dy * WIDTH + dx] == 0) {
            for (int k = 1; k * Math.max(dx, dy) < mCells.length; ++k) {
              for (int sign = -1; sign <= 1; sign += 2) {
                final int d = dy * WIDTH + sign * dx;
                mLine[SIZE + k * d] = d;
                mLine[SIZE - k * d] = d;
              }
            }
          }
        }
      }
    }

    private boolean allowed(final int cell, final int size) {
      if (size < 2 * mLimit) {
        return true;
      }
      // Clear all slope counts implicitly by advancing the base.
      mStamp += 8;
      if (mStamp == 0) {
        java.util.Arrays.fill(mCount, 0);
        mStamp = 8;
      }
      for (int i = 0; i < size; ++i) {
        final int line = mLine[SIZE + cell - mCells[i]];
        if (line != 0) {
          if ((mCount[line] & ~7) != mStamp) {
            mCount[line] = mStamp;
          }
          if (++mCount[line] == mStamp + mLimit) {
            return false;
          }
        }
      }
      return true;
    }

    // Redelmeier enumeration: each connected set has a unique first
    // frontier cell included in it. A rejected extension stays rejected
    // for every superset, so there is no need to specify a target size.
    private void search(final int size, final int start, final int end) {
      for (int i = start; i < end; ++i) {
        final int cell = mFrontier[i];
        final int x = cell % WIDTH;
        final int y = cell / WIDTH;
        if (mCol[x] < mLimit && mRow[y] < mLimit && mSum[x + y] < mLimit && mDiff[x - y + WIDTH] < mLimit && allowed(cell, size)) {
          if (size + 1 == mCells.length) {
            throw new UnsupportedOperationException("grid exhausted");
          }
          mBest = Math.max(mBest, size + 1);
          mCells[size] = cell;
          ++mCol[x];
          ++mRow[y];
          ++mSum[x + y];
          ++mDiff[x - y + WIDTH];
          int next = end;
          for (final int step : STEP) {
            final int q = cell + step;
            if (!mSeen[q]) {
              mSeen[q] = true;
              mFrontier[next++] = q;
            }
          }
          search(size + 1, i + 1, next);
          while (next > end) {
            mSeen[mFrontier[--next]] = false;
          }
          --mCol[x];
          --mRow[y];
          --mSum[x + y];
          --mDiff[x - y + WIDTH];
        }
      }
    }

    private Z run() {
      // Anchor the leftmost cell of the lowest row.
      final int origin = WIDTH + WIDTH / 2;
      java.util.Arrays.fill(mSeen, 0, origin + 1, true);
      mFrontier[0] = origin;
      search(0, 0, 1);
      return Z.valueOf(mBest);
    }
  }

  /** Construct the sequence. */
  public A380991() {
    // Exhaustive enumeration at n = 4 takes about five minutes.
    super(1, n -> n == 4 ? Z.valueOf(48) : compute(n));
  }

  /**
   * Enumerate admissible polyominoes without using cached terms.
   * @param n collinearity limit
   * @return largest size
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 4) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search((int) n).run();
  }
}
