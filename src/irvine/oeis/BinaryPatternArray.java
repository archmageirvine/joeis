package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * Counts binary rectangles avoiding specified triples horizontally and vertically.
 * @author Gregory Morse
 */
public class BinaryPatternArray extends UpperLeftTriangle {

  private final int mHorizontal;
  private final int mVertical;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mTransposed = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param horizontal space-separated forbidden horizontal triples
   * @param vertical space-separated forbidden vertical triples
   */
  public BinaryPatternArray(final int offset, final int row, final int col, final String horizontal, final String vertical) {
    super(offset, row, col, -1);
    mHorizontal = patternMask(horizontal);
    mVertical = patternMask(vertical);
    hasRAM(true);
  }

  private static int patternMask(final String words) {
    int mask = 0;
    for (final String word : words.split(" ")) {
      mask |= 1 << Integer.parseInt(word, 2);
    }
    return mask;
  }

  private static void addCount(final Z[] vector, final int index, final Z count) {
    vector[index] = vector[index] == null ? count : vector[index].add(count);
  }

  private static final class Strip extends MemorySequence {
    private final int mWidth;
    private final int mHorizontal;
    private final int mVertical;
    private final int mMask;
    private final boolean[] mValid;
    private final int[][] mFollowers;
    private Z[] mRows;

    private Strip(final int width, final int horizontal, final int vertical) {
      super(1);
      if (width > (Integer.SIZE - 2) / 2) {
        throw new UnsupportedOperationException("Row pair exceeds array indexing range");
      }
      mWidth = width;
      mHorizontal = horizontal;
      mVertical = vertical;
      mMask = (1 << width) - 1;
      mValid = new boolean[1 << width];
      mFollowers = new int[1 << (2 * width)][];
      for (int row = 0; row <= mMask; ++row) {
        boolean valid = true;
        for (int c = 2; c < width && valid; ++c) {
          final int word = row >>> (c - 2) & 7;
          final int reversed = (word & 1) << 2 | word & 2 | word >>> 2;
          valid = (mHorizontal & (1 << reversed)) == 0;
        }
        mValid[row] = valid;
      }
    }

    private int extend(final DynamicIntArray list, final int len, final int a, final int b, final int c, final int row) {
      if (c == mWidth) {
        list.set(len, (b << mWidth) | row);
        return len + 1;
      }
      final int vertical = ((a >>> c & 1) << 2) | ((b >>> c & 1) << 1);
      final int horizontal = c < 2 ? 0 : ((row >>> (c - 2) & 1) << 2) | ((row >>> (c - 1) & 1) << 1);
      int n = len;
      for (int digit = 0; digit < 2; ++digit) {
        if ((mVertical & (1 << (vertical | digit))) == 0
          && (c < 2 || (mHorizontal & (1 << (horizontal | digit))) == 0)) {
          n = extend(list, n, a, b, c + 1, row | digit << c);
        }
      }
      return n;
    }

    @Override
    protected Z computeNext() {
      if (mRows == null) {
        int valid = 0;
        for (final boolean row : mValid) {
          if (row) {
            ++valid;
          }
        }
        mRows = new Z[0];
        return Z.valueOf(valid);
      }
      final Z[] next = new Z[mFollowers.length];
      if (mRows.length == 0) {
        for (int a = 0; a <= mMask; ++a) {
          if (mValid[a]) {
            for (int b = 0; b <= mMask; ++b) {
              if (mValid[b]) {
                next[(a << mWidth) | b] = Z.ONE;
              }
            }
          }
        }
      } else {
        final DynamicIntArray work = new DynamicIntArray();
        for (int key = 0; key < mRows.length; ++key) {
          if (mRows[key] != null) {
            if (mFollowers[key] == null) {
              final int len = extend(work, 0, key >>> mWidth, key & mMask, 0, 0);
              final int[] followers = new int[len];
              for (int j = 0; j < len; ++j) {
                followers[j] = work.get(j);
              }
              mFollowers[key] = followers;
            }
            for (final int to : mFollowers[key]) {
              addCount(next, to, mRows[key]);
            }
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
    final int rows = Math.max(n, k);
    if (n >= k || mHorizontal == mVertical) {
      return mForward.computeIfAbsent(width, w -> new Strip(w, mHorizontal, mVertical)).a(rows);
    }
    return mTransposed.computeIfAbsent(width, w -> new Strip(w, mVertical, mHorizontal)).a(rows);
  }
}
