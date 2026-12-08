package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Permutations in arrays with rows and columns in nondecreasing residue order.
 * @author Gregory Morse
 */
public final class ModuloOrderedArrays {

  private static final int CACHE_LIMIT = 500000;
  private final int mDown;
  private final int[] mRemaining;
  private final int[] mRemainingByColumnResidue;
  private final int[] mLower;
  private final int[][] mUpper;
  private final int[] mHorizontal;
  private final int[] mVertical;
  private final long[] mPlace;
  private final Map<Object, Z> mCache = new HashMap<>();
  private final long mInventory;
  private final boolean mPacked;
  private final Z mLabels;

  private ModuloOrderedArrays(final int rows, final int columns, final int across, final int down) {
    mDown = down;
    final int size = Math.multiplyExact(rows, columns);
    final long lcm = (long) across / Functions.GCD.i(across, down) * down;
    final int types = (int) Math.min(lcm, size);
    mRemaining = new int[types];
    mRemainingByColumnResidue = new int[Math.min(down, size)];
    mLower = new int[columns];
    mUpper = new int[rows + 1][columns];
    mHorizontal = new int[types];
    mVertical = new int[types];
    mPlace = new long[types];
    long position = 1;
    Z labels = Z.ONE;
    for (int r = 0; r < types; ++r) {
      final int count = 1 + (int) ((size - 1L - r) / lcm);
      mHorizontal[r] = r % across;
      mVertical[r] = r % down;
      mRemaining[r] = count;
      mRemainingByColumnResidue[mVertical[r]] += count;
      mPlace[r] = position;
      position = position <= Long.MAX_VALUE / (count + 1L) ? position * (count + 1L) : 0;
      labels = labels.multiply(Functions.FACTORIAL.z(count));
    }
    // The full inventory has all of its mixed-radix digits at their maxima.
    mInventory = position - 1;
    for (int c = 0; c < columns; ++c) {
      position = position <= Long.MAX_VALUE / down ? position * down : 0;
    }
    mPacked = position != 0;
    mLabels = labels;
  }

  private static void appendInt(final StringBuilder key, final int value) {
    key.append((char) (value >>> 16)).append((char) value);
  }

  private Object key(final long inventory) {
    if (mPacked) {
      long key = inventory;
      for (final int lower : mLower) {
        key = key * mDown + lower;
      }
      return Long.valueOf(key);
    }
    // Keep an exact key even when the mixed-radix encoding cannot fit.
    final StringBuilder key = new StringBuilder();
    for (final int count : mRemaining) {
      appendInt(key, count);
    }
    for (final int lower : mLower) {
      appendInt(key, lower);
    }
    return key.toString();
  }

  private Z rows(final int left, final long inventory) {
    if (left == 0) {
      return Z.ONE;
    }
    // A residue <= r must still fit in columns whose last residue is <= r.
    final int[] upper = mUpper[left];
    Arrays.fill(upper, mRemainingByColumnResidue.length - 1);
    int demand = 0;
    for (int r = 0; r < mRemainingByColumnResidue.length; ++r) {
      demand += mRemainingByColumnResidue[r];
      int columns = 0;
      for (final int lower : mLower) {
        if (lower <= r) {
          ++columns;
        }
      }
      if (demand > (long) columns * left) {
        return Z.ZERO;
      }
      if (columns > 0 && demand == (long) columns * left) {
        // Every remaining slot in these columns is needed by these residues.
        for (int c = 0; c < mLower.length; ++c) {
          if (mLower[c] <= r) {
            upper[c] = Math.min(upper[c], r);
          }
        }
      }
    }
    final Object key = key(inventory);
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    final Z count = row(left, 0, 0, inventory);
    if (mCache.size() < CACHE_LIMIT) {
      mCache.put(key, count);
    }
    return count;
  }

  private Z row(final int left, final int column, final int minAcross, final long inventory) {
    if (column == mLower.length) {
      return rows(left - 1, inventory);
    }
    final int minDown = mLower[column];
    Z count = Z.ZERO;
    for (int r = 0; r < mRemaining.length; ++r) {
      if (mRemaining[r] != 0) {
        final int horizontal = mHorizontal[r];
        final int vertical = mVertical[r];
        if (horizontal >= minAcross && vertical >= minDown && vertical <= mUpper[left][column]) {
          mLower[column] = vertical;
          --mRemaining[r];
          --mRemainingByColumnResidue[vertical];
          count = count.add(row(left, column + 1, horizontal, inventory - mPlace[r]));
          ++mRemaining[r];
          ++mRemainingByColumnResidue[vertical];
        }
      }
    }
    mLower[column] = minDown;
    return count;
  }

  /**
   * Count arrays containing each integer from zero to rows*columns-1 exactly once.
   * @param rows number of rows
   * @param columns number of columns
   * @param across modulus for comparing adjacent entries in a row
   * @param down modulus for comparing adjacent entries in a column
   * @return the number of arrays
   */
  public static Z count(final int rows, final int columns, final int across, final int down) {
    if (rows == 0 || columns == 0) {
      return Z.ONE;
    }
    if (rows < columns) {
      return count(columns, rows, down, across);
    }
    if (columns == 1) {
      Z count = Z.ONE;
      for (int r = 0; r < Math.min(rows, down); ++r) {
        count = count.multiply(Functions.FACTORIAL.z(1 + (rows - 1 - r) / down));
      }
      return count;
    }
    final ModuloOrderedArrays counter = new ModuloOrderedArrays(rows, columns, across, down);
    // Labels in each joint residue class are interchangeable and distinct.
    return counter.rows(rows, counter.mInventory).multiply(counter.mLabels);
  }
}
