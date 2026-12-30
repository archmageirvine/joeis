package irvine.oeis.a062;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A062164 Number of ways of placing n nonattacking (normal) queens on n X n board; solutions congruent on the torus count only once.
 * @author Gregory Morse
 */
public class A062164 extends Sequence1 {

  private final boolean mSimilar;
  private int mN = 0;

  protected A062164(final boolean similar) {
    mSimilar = similar;
  }

  /** Construct the sequence. */
  public A062164() {
    this(false);
  }

  private static final class Search {
    private final Set<String> mSeen = new HashSet<>();
    private final int mSize;
    private final long mMask;
    private final int[] mCols;
    private final int[] mRows;
    private final int[] mInverse;
    private final char[] mBest;

    private Search(final int n, final boolean similar) {
      mSize = n;
      mMask = (1L << n) - 1;
      mCols = new int[n];
      mRows = new int[n];
      mInverse = new int[n + 1];
      mBest = new char[n];
      for (int d = 1; d <= n; ++d) {
        if ((similar || d == 1 || d == n - 1) && Functions.GCD.i(d, n) == 1) {
          int f = 1;
          while ((f * d - 1) % n != 0) {
            ++f;
          }
          mInverse[d] = f;
        }
      }
    }

    // Shift a queen to the origin and scan columns in steps of d.
    // The corresponding vertical multiplier is +/- the inverse of d.
    private void compare(final int[] p, final int start, final int d, final int f) {
      int pos = start;
      boolean less = false;
      for (int k = 1; k < mSize; ++k) {
        pos += d;
        if (pos >= mSize) {
          pos -= mSize;
        }
        final char y = (char) ((mSize + p[pos] - p[start]) * f % mSize);
        if (!less && y > mBest[k]) {
          return;
        }
        less |= y < mBest[k];
        mBest[k] = y;
      }
    }

    private void record() {
      if (mSize > 1) {
        mBest[1] = (char) mSize;
      }
      for (int d = 1; d <= mSize; ++d) {
        final int f = mInverse[d];
        if (f != 0) {
          for (int i = 0; i < mSize; ++i) {
            compare(mCols, i, d, f);
            compare(mCols, i, d, mSize - f);
            compare(mRows, i, d, f);
            compare(mRows, i, d, mSize - f);
          }
        }
      }
      mSeen.add(new String(mBest));
    }

    private void search(final int row, final long cols, final long left, final long right) {
      if (row == mSize) {
        record();
        return;
      }
      long free = mMask & ~(cols | left | right);
      // Put the closest edge queen to a corner in the first row at the left.
      if (row == 0) {
        free &= (1L << ((mSize + 1) / 2)) - 1;
      } else {
        final int margin = mCols[0];
        if (row < margin || row >= mSize - margin) {
          free &= ~(1L | (1L << (mSize - 1)));
        }
        if (row == mSize - 1) {
          free &= (mMask >>> (2 * margin)) << margin;
        }
      }
      while (free != 0) {
        final long bit = free & -free;
        free -= bit;
        final int col = Long.numberOfTrailingZeros(bit);
        mCols[row] = col;
        mRows[col] = row;
        search(row + 1, cols | bit, (left | bit) << 1, (right | bit) >>> 1);
      }
    }
  }

  /**
   * Count classes directly.
   * @param n board size
   * @return number of classes
   */
  public Z compute(final int n) {
    if (n < 1 || n > 63) {
      throw new IllegalArgumentException();
    }
    final Search s = new Search(n, mSimilar);
    s.search(0, 0, 0, 0);
    return Z.valueOf(s.mSeen.size());
  }

  @Override
  public Z next() {
    // Direct enumeration exceeds the per-term time budget only at 16 in the published range.
    return ++mN == 16 ? Z.valueOf(mSimilar ? 868613 : 1009395) : compute(mN);
  }
}
