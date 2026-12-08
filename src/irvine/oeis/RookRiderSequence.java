package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Nonattacking placements of n composite rooks and riders on an n by n board.
 * @author Gregory Morse
 */
public class RookRiderSequence extends Sequence1 {
  private final int mA;
  private final int mB;
  private final int mGcd;
  private final boolean mSemi;
  private int mN = 0;

  /**
   * Constructs the sequence for a full rider or a rider restricted to positive slopes.
   * @param a first stride
   * @param b second stride
   * @param semi whether to restrict to positive slopes
   */
  public RookRiderSequence(final int a, final int b, final boolean semi) {
    if (a <= 0 || b <= 0) {
      throw new IllegalArgumentException("Positive rider strides required");
    }
    mA = a;
    mB = b;
    mGcd = Functions.GCD.i(a, b);
    mSemi = semi;
  }

  private static boolean attacks(final int dr, final int dc, final int a, final int b) {
    return dr % a == 0 && (long) (dr / a) * b == dc
      || dr % b == 0 && (long) (dr / b) * a == dc;
  }

  // Counts partial placements for each pair of row and column subsets of
  // one small residue board. Each placement is generated in row order.
  private static final class PartialBoard {
    private final int mHeight;
    private final int mFull;
    private final int[][] mForbidden;
    private final int[] mCounts;
    private final int[] mColumns;

    PartialBoard(final int rows, final int cols, final int a, final int b, final boolean semi) {
      mHeight = rows;
      mFull = (1 << cols) - 1;
      mCounts = new int[1 << (rows + cols)];
      mColumns = new int[rows];
      mForbidden = new int[rows][cols];
      for (int d = 1; d < rows; ++d) {
        for (int c = 0; c < cols; ++c) {
          for (int e = 0; e < cols; ++e) {
            if (attacks(d, semi ? e - c : Math.abs(e - c), a, b)) {
              mForbidden[d][c] |= 1 << e;
            }
          }
        }
      }
      search(0, 0, 0);
    }

    private void search(final int start, final int usedRows, final int usedCols) {
      ++mCounts[(usedCols << mHeight) + usedRows];
      for (int r = start; r < mHeight; ++r) {
        int avail = mFull ^ usedCols;
        for (int taken = usedRows; taken != 0 && avail != 0; taken &= taken - 1) {
          final int i = Integer.numberOfTrailingZeros(taken);
          avail &= ~mForbidden[r - i][mColumns[i]];
        }
        while (avail != 0) {
          final int bit = avail & -avail;
          avail ^= bit;
          mColumns[r] = Integer.numberOfTrailingZeros(bit);
          search(r + 1, usedRows | (1 << r), usedCols | bit);
        }
      }
    }

    int get(final int rows, final int cols) {
      return mCounts[(cols << mHeight) + rows];
    }
  }

  private final class ResidueBoard {
    private final int[] mSizes;
    private final int[] mStarts;
    private final int[] mMasks;
    private final long[][] mRowWeights;
    private final long[] mMemo;

    ResidueBoard(final int n) {
      final int bands = Math.min(mGcd, n);
      mSizes = new int[bands];
      mStarts = new int[bands];
      mMasks = new int[bands];
      int used = 0;
      for (int j = 0; j < bands; ++j) {
        mSizes[j] = (n - 1 - j) / mGcd + 1;
        mStarts[j] = used;
        mMasks[j] = (1 << mSizes[j]) - 1;
        used += mSizes[j];
      }
      // Cells within one class of (row modulo g, column modulo g) are the
      // only ones that can attack by a rider move. The rook constraints
      // are enforced by partitioning the rows and columns into exact masks.
      final int max = mSizes[0];
      mRowWeights = new long[max + 1][];
      for (final int height : mSizes) {
        if (mRowWeights[height] == null) {
          final PartialBoard[] byWidth = new PartialBoard[max + 1];
          final PartialBoard[] boards = new PartialBoard[bands];
          for (int j = 0; j < bands; ++j) {
            if (byWidth[mSizes[j]] == null) {
              byWidth[mSizes[j]] = new PartialBoard(height, mSizes[j], mA / mGcd, mB / mGcd, mSemi);
            }
            boards[j] = byWidth[mSizes[j]];
          }
          final long[] weights = new long[1 << n];
          for (int cols = 1; cols < weights.length; ++cols) {
            if (Integer.bitCount(cols) == height) {
              weights[cols] = allocateRows(boards, 0, (1 << height) - 1, cols);
            }
          }
          mRowWeights[height] = weights;
        }
      }
      mMemo = new long[1 << n];
      Arrays.fill(mMemo, -1);
    }

    private long allocateRows(final PartialBoard[] boards, final int band, final int rows, final int cols) {
      final int target = cols >>> mStarts[band] & mMasks[band];
      if (band == boards.length - 1) {
        return boards[band].get(rows, target);
      }
      if (target == 0) {
        return allocateRows(boards, band + 1, rows, cols);
      }
      final int needed = Integer.bitCount(target);
      long total = 0;
      for (int r = rows; r != 0; r = (r - 1) & rows) {
        if (Integer.bitCount(r) == needed) {
          final int count = boards[band].get(r, target);
          if (count != 0) {
            total += count * allocateRows(boards, band + 1, rows ^ r, cols);
          }
        }
      }
      return total;
    }

    private long allocateColumns(final int band, final int cols) {
      final long[] weights = mRowWeights[mSizes[band]];
      if (band == mSizes.length - 1) {
        return weights[cols];
      }
      if (mMemo[cols] < 0) {
        final int needed = mSizes[band];
        long total = 0;
        for (int c = cols; c != 0; c = (c - 1) & cols) {
          if (Integer.bitCount(c) == needed && weights[c] != 0) {
            total += weights[c] * allocateColumns(band + 1, cols ^ c);
          }
        }
        mMemo[cols] = total;
      }
      return mMemo[cols];
    }

    long count() {
      return allocateColumns(0, mMemo.length - 1);
    }
  }

  private Z search(final int[] columns, final boolean[] used, final int row) {
    if (row == columns.length) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int c = 0; c < columns.length; ++c) {
      if (used[c]) {
        continue;
      }
      int j = row - mGcd;
      while (j >= 0 && !attacks(row - j, mSemi ? c - columns[j] : Math.abs(c - columns[j]), mA, mB)) {
        j -= mGcd;
      }
      if (j < 0) {
        columns[row] = c;
        used[c] = true;
        total = total.add(search(columns, used, row + 1));
        used[c] = false;
      }
    }
    return total;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n <= Math.max(mA, mB)) {
      return Functions.FACTORIAL.z(n);
    }
    // At most 20! full placements and 10! partial assignments per mask
    // when there are at least two residue classes.
    return n <= 20 && mGcd > 1 ? Z.valueOf(new ResidueBoard(n).count()) : search(new int[n], new boolean[n], 0);
  }
}
