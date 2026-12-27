package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts binary arrays subject to contiguous blocks of ones in specified directions.
 * @author Gregory Morse
 */
public final class BinaryUnimodalArrays {

  /** Require contiguous ones in each row. */
  public static final int ROWS = 1;
  /** Require contiguous ones in each column. */
  public static final int COLUMNS = 2;
  /** Require contiguous ones in each diagonal. */
  public static final int DIAGONALS = 4;
  /** Require contiguous ones in each antidiagonal. */
  public static final int ANTIDIAGONALS = 8;
  /** Require nondecreasing diagonals. */
  public static final int INCREASING_DIAGONALS = 16;
  /** Require nondecreasing antidiagonals. */
  public static final int INCREASING_ANTIDIAGONALS = 32;

  private static final class Transfer {
    private final int mW;
    private final int mMask;
    private final int mRules;
    private final int[][] mChoices;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<Long, Z> mStates = Map.of(0L, Z.ONE);

    Transfer(final int width, final int rules) {
      mW = width;
      mMask = (1 << width) - 1;
      mRules = rules;
      final List<Integer> rows = new ArrayList<>();
      rows.add(0);
      if ((mRules & ROWS) != 0) {
        for (int k = 1; k <= width; ++k) {
          for (int j = 0; j + k <= width; ++j) {
            rows.add(((1 << k) - 1) << j);
          }
        }
      } else {
        for (int row = 1; row <= mMask; ++row) {
          rows.add(row);
        }
      }
      mChoices = new int[mMask + 1][];
      for (int available = 0; available <= mMask; ++available) {
        final int allowed = available;
        mChoices[allowed] = rows.stream().mapToInt(Integer::intValue).filter(r -> (r & allowed) == r).toArray();
      }
      mTotals.add(Z.ONE);
    }

    Z count(final int height) {
      while (mTotals.size() <= height) {
        final Map<Long, Z> next = new HashMap<>();
        for (final Map.Entry<Long, Z> e : mStates.entrySet()) {
          final long state = e.getKey();
          final int previous = (int) state & mMask;
          final int right = (previous << 1) & mMask;
          final int left = previous >>> 1;
          final int colClosed = (int) (state >>> mW) & mMask;
          final int diagClosed = ((int) (state >>> (2 * mW)) << 1) & mMask;
          final int antiClosed = ((int) (state >>> (3 * mW)) & mMask) >>> 1;
          final int allowed = mMask ^ (colClosed | diagClosed | antiClosed);
          final int required = ((mRules & INCREASING_DIAGONALS) == 0 ? 0 : right)
            | ((mRules & INCREASING_ANTIDIAGONALS) == 0 ? 0 : left);
          if ((allowed & required) != required) {
            continue;
          }
          for (final int row : mChoices[allowed]) {
            if ((row & required) != required) {
              continue;
            }
            final int col = (mRules & COLUMNS) == 0 ? 0 : colClosed | (previous & ~row);
            final int diag = (mRules & DIAGONALS) == 0 ? 0 : diagClosed | (right & ~row);
            final int anti = (mRules & ANTIDIAGONALS) == 0 ? 0 : antiClosed | (left & ~row);
            final long key = row | ((long) col << mW) | ((long) diag << (2 * mW)) | ((long) anti << (3 * mW));
            next.merge(key, e.getValue(), Z::add);
          }
        }
        Z sum = Z.ZERO;
        for (final Z value : next.values()) {
          sum = sum.add(value);
        }
        mStates = next;
        mTotals.add(sum);
      }
      return mTotals.get(height);
    }
  }

  private final int mRules;
  private final Map<Integer, Transfer> mTransfers = new HashMap<>();

  /**
   * Choose the constraints.
   * @param rules bitwise union of the direction restrictions
   */
  public BinaryUnimodalArrays(final int rules) {
    mRules = rules;
  }

  /**
   * Count arrays with the given dimensions.
   * @param height number of rows
   * @param width number of columns
   * @return the number of admissible arrays
   */
  public Z count(final int height, final int width) {
    if (width > height) {
      // Transposition exchanges rows with columns. If needed, a half turn
      // restores the orientation of a nondecreasing antidiagonal.
      final int rules = (mRules & ~(ROWS | COLUMNS)) | ((mRules & ROWS) << 1) | ((mRules & COLUMNS) >>> 1);
      return mTransfers.computeIfAbsent(~height, k -> new Transfer(height, rules)).count(width);
    }
    return mTransfers.computeIfAbsent(width, k -> new Transfer(width, mRules)).count(height);
  }
}
