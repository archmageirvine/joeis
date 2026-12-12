package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts grids with a prescribed zero or nonzero cardinal-neighbor residual.
 * @author Gregory Morse
 */
final class GridResidueKernel {

  private final int mQ;
  private final int mWidth;
  private final boolean mZero;
  private final List<Z> mTotals = new ArrayList<>();
  private int[][] mPrevious;
  private int[][] mCurrent;

  GridResidueKernel(final int q, final int width, final boolean zero) {
    mQ = q;
    mWidth = width;
    mZero = zero;
    mPrevious = new int[width][width];
    mCurrent = new int[width][width];
    for (int i = 0; i < width; ++i) {
      mCurrent[i][i] = 1;
    }
  }

  private void advance() {
    // The top exterior row is zero and the first row is arbitrary.
    // These matrices express two consecutive rows in the first-row coordinates.
    final int[][] next = new int[mWidth][mWidth];
    for (int i = 0; i < mWidth; ++i) {
      for (int j = 0; j < mWidth; ++j) {
        next[i][j] = Math.floorMod(mCurrent[i][j] - mPrevious[i][j]
          - (i == 0 ? 0 : mCurrent[i - 1][j]) - (i + 1 == mWidth ? 0 : mCurrent[i + 1][j]), mQ);
      }
    }
    mPrevious = mCurrent;
    mCurrent = next;
  }

  private static final class Reduction {
    private final int[][] mRows;
    private final int[] mPivot;
    private final int[] mFree;

    private Reduction(final int[][] matrix, final int width, final int q) {
      mRows = new int[matrix.length][];
      for (int j = 0; j < matrix.length; ++j) {
        mRows[j] = matrix[j].clone();
      }
      final int[] pivots = new int[width];
      final int[] free = new int[width];
      int r = 0;
      int f = 0;
      for (int col = 0; col < width; ++col) {
        int p = r;
        while (p < mRows.length && (mRows[p][col] == 0 || q == 4 && (mRows[p][col] & 1) == 0)) {
          ++p;
        }
        if (p == mRows.length) {
          free[f++] = col;
        } else {
          pivots[r] = col;
          final int[] swap = mRows[r];
          mRows[r] = mRows[p];
          mRows[p] = swap;
          // All the units of Z/qZ are self-inverse for q = 2, 3, 4.
          final int unit = mRows[r][col];
          for (int j = 0; j < width; ++j) {
            mRows[r][j] = (mRows[r][j] * unit) % q;
          }
          for (int i = 0; i < mRows.length; ++i) {
            if (i != r) {
              final int factor = mRows[i][col];
              if (factor != 0) {
                for (int j = 0; j < width; ++j) {
                  mRows[i][j] = Math.floorMod(mRows[i][j] - factor * mRows[r][j], q);
                }
              }
            }
          }
          ++r;
        }
      }
      mPivot = Arrays.copyOf(pivots, r);
      mFree = Arrays.copyOf(free, f);
    }

    private void complete(final int[] variables, final int q) {
      for (int i = 0; i < mPivot.length; ++i) {
        int value = 0;
        for (final int j : mFree) {
          value = (value + mRows[i][j] * variables[j]) % q;
        }
        variables[mPivot[i]] = value == 0 ? 0 : q - value;
      }
    }

    private Reduction lowBits() {
      // After eliminating the unit pivots modulo 4, every remaining entry is even.
      // Dividing the remaining equations by 2 constrains only the parity of the free coordinates.
      final int[][] divided = new int[mRows.length - mPivot.length][mFree.length];
      for (int r = 0; r < divided.length; ++r) {
        for (int j = 0; j < mFree.length; ++j) {
          divided[r][j] = mRows[mPivot.length + r][mFree[j]] / 2;
        }
      }
      return new Reduction(divided, mFree.length, 2);
    }
  }

  private final class Weights {
    private final Reduction mReduced;
    private final int mHeight;
    private final int[] mFirst = new int[mWidth];
    private final int[] mPreviousRow = new int[mWidth];
    private final int[] mRow = new int[mWidth];
    private final int[] mFollowing = new int[mWidth];
    private final Map<Integer, Z> mPowers = new HashMap<>();
    private Z mTotal = Z.ZERO;

    private Weights(final Reduction reduced, final int height) {
      mReduced = reduced;
      mHeight = height;
    }

    private void add() {
      mReduced.complete(mFirst, mQ);
      Arrays.fill(mPreviousRow, 0);
      System.arraycopy(mFirst, 0, mRow, 0, mWidth);
      int weight = 0;
      int[] previous = mPreviousRow;
      int[] current = mRow;
      int[] following = mFollowing;
      for (int r = 0; r < mHeight; ++r) {
        for (int c = 0; c < mWidth; ++c) {
          if (current[c] != 0) {
            ++weight;
          }
          following[c] = Math.floorMod(current[c] - previous[c]
            - (c == 0 ? 0 : current[c - 1]) - (c + 1 == mWidth ? 0 : current[c + 1]), mQ);
        }
        final int[] spare = previous;
        previous = current;
        current = following;
        following = spare;
      }
      // Character orthogonality leaves just the transpose kernel. Since I-A
      // is symmetric, the same recurrence enumerates it. Each coordinate
      // contributes q-1 if the character is trivial, and -1 otherwise.
      final Z value = mPowers.computeIfAbsent(weight, w -> Z.valueOf(mQ - 1).pow((long) mHeight * mWidth - w));
      mTotal = (weight & 1) == 0 ? mTotal.add(value) : mTotal.subtract(value);
    }

    private void highBits(final int pos) {
      if (pos == mReduced.mFree.length) {
        add();
      } else {
        final int col = mReduced.mFree[pos];
        highBits(pos + 1);
        mFirst[col] ^= 2;
        highBits(pos + 1);
        mFirst[col] ^= 2;
      }
    }

    private void lowBits(final Reduction low, final int[] bits, final int pos) {
      if (pos == low.mFree.length) {
        low.complete(bits, 2);
        for (int j = 0; j < bits.length; ++j) {
          mFirst[mReduced.mFree[j]] = bits[j];
        }
        highBits(0);
      } else {
        final int col = low.mFree[pos];
        for (int bit = 0; bit < 2; ++bit) {
          bits[col] = bit;
          lowBits(low, bits, pos + 1);
        }
      }
    }

    private void field(final int pos) {
      if (pos == mReduced.mFree.length) {
        add();
      } else {
        final int col = mReduced.mFree[pos];
        for (int v = 0; v < mQ; ++v) {
          mFirst[col] = v;
          field(pos + 1);
        }
      }
    }
  }

  private Z evaluate(final int height) {
    final Reduction reduced = new Reduction(mCurrent, mWidth, mQ);
    final Reduction low = mQ == 4 ? reduced.lowBits() : null;
    if (mZero) {
      return low == null ? Z.valueOf(mQ).pow(reduced.mFree.length) : Z.ONE.shiftLeft(reduced.mFree.length + low.mFree.length);
    }
    final Weights weights = new Weights(reduced, height);
    if (low == null) {
      weights.field(0);
    } else {
      weights.lowBits(low, new int[reduced.mFree.length], 0);
    }
    return weights.mTotal;
  }

  Z count(final int height) {
    while (mTotals.size() < height) {
      advance();
      mTotals.add(evaluate(mTotals.size() + 1));
    }
    return mTotals.get(height - 1);
  }
}
