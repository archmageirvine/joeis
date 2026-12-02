package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * Counts finite-alphabet arrays with given line-sum or perimeter constraints in every 3 by 3 window.
 * @author Gregory Morse
 */
public class LocalLineSumArray extends UpperLeftTriangle {

  private final int mQ;
  private final int mHorizontal;
  private final int mVertical;
  private final int mDiagonal;
  private final int mAntidiagonal;
  private boolean[] mPerimeters;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mTransposed = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param horizontal bit mask of allowed row sums
   * @param vertical bit mask of allowed column sums
   * @param diagonal bit mask of allowed diagonal sums
   * @param antidiagonal bit mask of allowed antidiagonal sums
   */
  public LocalLineSumArray(final int offset, final int row, final int col, final int alphabet,
                           final int horizontal, final int vertical, final int diagonal, final int antidiagonal) {
    super(offset, row, col, -1);
    mQ = alphabet;
    mHorizontal = horizontal;
    mVertical = vertical;
    mDiagonal = diagonal;
    mAntidiagonal = antidiagonal;
    hasRAM(true);
  }

  /**
   * Construct the array for binary rectangles with prescribed perimeter words.
   * Each word can start at any position on the clockwise perimeter.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param perimeters space-separated binary words of length eight
   */
  public LocalLineSumArray(final int offset, final int row, final int col, final String perimeters) {
    this(offset, row, col, 2, 15, 15, 15, 15);
    mPerimeters = new boolean[256];
    for (final String word : perimeters.split(" ")) {
      int p = Integer.parseInt(word, 2);
      for (int i = 0; i < 8; ++i) {
        mPerimeters[p] = true;
        p = (p << 1 & 255) | p >>> 7;
      }
    }
  }

  private static boolean allowed(final int mask, final int sum) {
    return (mask & (1 << sum)) != 0;
  }

  private static void addCount(final Z[] vector, final int index, final Z count) {
    vector[index] = vector[index] == null ? count : vector[index].add(count);
  }

  private final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mH;
    private final int mV;
    private final boolean mSwap;
    private final int[] mPowers;
    private final int[] mIds;
    private final int[] mLegal;
    private final int[][] mFollowers;
    private Z[] mRows;
    private int mHeight;

    private Strip(final int width, final int horizontal, final int vertical, final boolean swap) {
      super(1);
      mWidth = width;
      mH = horizontal;
      mV = vertical;
      mSwap = swap;
      mPowers = new int[width + 1];
      mPowers[0] = 1;
      for (int c = 1; c < mPowers.length; ++c) {
        mPowers[c] = Math.multiplyExact(mPowers[c - 1], mQ);
      }
      mIds = new int[mPowers[width]];
      final DynamicIntArray list = new DynamicIntArray();
      final int len = grow(list, 0, 0, 0, -1, -1, 0);
      mLegal = new int[len];
      for (int i = 0; i < len; ++i) {
        final int r = list.get(i);
        mLegal[i] = r;
        mIds[r] = i;
      }
      mFollowers = new int[Math.multiplyExact(len, len)][];
    }

    private int digit(final int row, final int col) {
      return row / mPowers[col] % mQ;
    }

    private boolean perimeter(final int col, final int above, final int middle, final int row, final int x) {
      if (mPerimeters == null || col < 2) {
        return true;
      }
      final int p = digit(above, col - 2) << 7 | digit(above, col - 1) << 6 | digit(above, col) << 5
        | digit(middle, col) << 4 | x << 3 | digit(row, col - 1) << 2 | digit(row, col - 2) << 1
        | digit(middle, col - 2);
      return mPerimeters[mSwap ? Integer.reverse(p) >>> 24 : p];
    }

    // Enumerate the legal rows, or only those which can follow the two given rows.
    private int grow(final DynamicIntArray list, final int len, final int col, final int row,
                     final int above, final int middle, final int base) {
      if (col == mWidth) {
        list.set(len, above < 0 ? row : base + mIds[row]);
        return len + 1;
      }
      final int h = col < 2 ? 0 : digit(row, col - 2) + digit(row, col - 1);
      final int v = above < 0 ? 0 : digit(above, col) + digit(middle, col);
      final int d = above < 0 || col < 2 ? 0 : digit(above, col - 2) + digit(middle, col - 1);
      final int a = above < 0 || col + 2 >= mWidth ? 0 : digit(above, col + 2) + digit(middle, col + 1);
      int n = len;
      for (int x = 0; x < mQ; ++x) {
        if ((col < 2 || allowed(mH, h + x))
          && (above < 0 || allowed(mV, v + x)
            && (col < 2 || allowed(mDiagonal, d + x))
            && (col + 2 >= mWidth || allowed(mAntidiagonal, a + x))
            && perimeter(col, above, middle, row, x))) {
          n = grow(list, n, col + 1, row + x * mPowers[col], above, middle, base);
        }
      }
      return n;
    }

    @Override
    protected Z computeNext() {
      if (++mHeight < 3) {
        return Z.valueOf(mQ).pow((long) mWidth * mHeight);
      }
      final Z[] next = new Z[mFollowers.length];
      final DynamicIntArray list = new DynamicIntArray();
      for (int k = 0; k < next.length; ++k) {
        final Z count = mRows == null ? Z.ONE : mRows[k];
        if (count != null) {
          if (mFollowers[k] == null) {
            final int b = k % mLegal.length;
            final int size = grow(list, 0, 0, 0, mLegal[k / mLegal.length], mLegal[b], b * mLegal.length);
            final int[] dest = new int[size];
            for (int j = 0; j < size; ++j) {
              dest[j] = list.get(j);
            }
            mFollowers[k] = dest;
          }
          for (final int to : mFollowers[k]) {
            addCount(next, to, count);
          }
        }
      }
      mRows = next;
      Z total = Z.ZERO;
      for (final Z n : next) {
        if (n != null) {
          total = total.add(n);
        }
      }
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    if (width < 3) {
      return Z.valueOf(mQ).pow((long) width * height);
    }
    if (n >= k || mPerimeters == null && mHorizontal == mVertical) {
      return mForward.computeIfAbsent(width, w -> new Strip(w, mHorizontal, mVertical, false)).a(height);
    }
    return mTransposed.computeIfAbsent(width, w -> new Strip(w, mVertical, mHorizontal, true)).a(height);
  }
}
