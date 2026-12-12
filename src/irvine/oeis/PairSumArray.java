package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Rectangles ordered by the sums of horizontal and vertical adjacent pairs.
 * @author Gregory Morse
 */
public final class PairSumArray {

  private final int mBase;
  private final boolean mLexicographic;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private Strip mStrip;

  /**
   * Define the order condition.
   * @param maximum largest entry (the smallest is zero)
   * @param lexicographic compare the full rows and columns of pair sums
   *                      rather than individual neighboring pair sums
   */
  public PairSumArray(final int maximum, final boolean lexicographic) {
    mBase = maximum + 1;
    mLexicographic = lexicographic;
  }

  private static Z add(final Z a, final Z b) {
    return a == null ? b : b == null ? a : a.add(b);
  }

  private abstract class Strip {
    final int mSize;
    final int mWidth;
    int mHeight = 1;

    private Strip(final int width) {
      mWidth = width;
      int size = 1;
      for (int j = 0; j < width; ++j) {
        size = Math.multiplyExact(size, mBase);
      }
      mSize = size;
    }

    abstract Z step();
  }

  private final class LocalStrip extends Strip {
    private Z[] mState;

    private LocalStrip(final int width) {
      super(width);
      mState = new Z[mSize];
      Arrays.fill(mState, Z.ONE);
    }

    @Override
    Z step() {
      // Pack the partly replaced row in the low digits and the previous
      // row's last consumed entry in the extra high digit.
      Z[] from = new Z[Math.multiplyExact(mSize, mBase)];
      Z[] to = new Z[from.length];
      for (int row = 0; row < mSize; row += mBase) {
        for (int u = 0; u < mBase; ++u) {
          Arrays.fill(from, row + u * mSize, row + u * mSize + mBase, mState[row + u]);
        }
      }
      for (int j = 1, stride = 1; j < mWidth; ++j, stride *= mBase) {
        Arrays.fill(to, null);
        final int step = stride * mBase;
        final int block = step * mBase;
        for (int suffix = 0; suffix < mSize; suffix += block) {
          for (int i = 0; i < step; ++i) {
            final int x = i / stride;
            final int offset = suffix + i;
            for (int v = 0; v < mBase; ++v) {
              // For the 2 X 2 block (u,v)/(x,y), the two inequalities
              // are equivalent to y >= u + abs(x - v).
              final int delta = Math.abs(x - v);
              Z sum = null;
              for (int y = delta, u = 0; y < mBase; ++y, ++u) {
                sum = add(sum, from[offset + v * step + u * mSize]);
                to[offset + y * step + v * mSize] = sum;
              }
            }
          }
        }
        final Z[] swap = from;
        from = to;
        to = swap;
      }
      Z total = Z.ZERO;
      for (int row = 0; row < mSize; ++row) {
        Z sum = null;
        for (int u = 0; u < mBase; ++u) {
          sum = add(sum, from[row + u * mSize]);
        }
        mState[row] = sum;
        total = add(total, sum);
      }
      return total;
    }
  }

  private final class LexStrip extends Strip {
    private final int mMask;
    private final int[] mRankStart;
    private final int[] mRankEnd;
    private final int[][] mDifference;
    private final long[][] mComparison;
    private Z[][] mState;

    private LexStrip(final int width) {
      super(width);
      mMask = (1 << (width - 1)) - 1;
      final Integer[] words = new Integer[mSize];
      final long[] keys = new long[mSize];
      final int[][] differences = new int[mSize][width - 1];
      for (int k = 0; k < mSize; ++k) {
        words[k] = k;
        long key = 0;
        int word = k;
        int left = word % mBase;
        for (int j = 0; j < width - 1; ++j) {
          word /= mBase;
          final int right = word % mBase;
          differences[k][j] = right - left;
          key = key * (2 * mBase - 1) + left + right;
          left = right;
        }
        keys[k] = key;
      }
      Arrays.sort(words, Comparator.comparingLong(k -> keys[k]));
      mRankStart = new int[mSize];
      mRankEnd = new int[mSize];
      mDifference = new int[mSize][];
      for (int start = 0; start < mSize;) {
        int end = start + 1;
        while (end < mSize && keys[words[start]] == keys[words[end]]) {
          ++end;
        }
        for (int i = start; i < end; ++i) {
          mRankStart[i] = start;
          mRankEnd[i] = end;
          mDifference[i] = differences[words[i]];
        }
        start = end;
      }
      mComparison = mSize <= 1024 ? new long[mSize][] : null;
      if (mComparison != null) {
        for (int r = 0; r < mSize; ++r) {
          mComparison[r] = new long[mSize - mRankStart[r]];
          for (int s = mRankStart[r]; s < mSize; ++s) {
            mComparison[r][s - mRankStart[r]] = compare(r, s);
          }
        }
      }
      mState = new Z[mSize][mMask + 1];
      for (final Z[] row : mState) {
        row[mMask] = Z.ONE;
      }
    }

    private long compare(final int old, final int next) {
      int lower = 0;
      int equal = 0;
      final int[] a = mDifference[old];
      final int[] b = mDifference[next];
      for (int j = 0; j < a.length; ++j) {
        final int d = a[j] + b[j];
        if (d < 0) {
          lower |= 1 << j;
        } else if (d == 0) {
          equal |= 1 << j;
        }
      }
      return (long) lower << (mWidth - 1) | equal;
    }

    @Override
    Z step() {
      final Z[][] next = new Z[mSize][mMask + 1];
      // Once every column comparison is strict, any weakly greater
      // horizontal-sum word is an allowed successor.
      Z prefix = null;
      for (int i = 0; i < mSize;) {
        final int end = mRankEnd[i];
        for (int k = i; k < end; ++k) {
          prefix = add(prefix, mState[k][0]);
        }
        for (; i < end; ++i) {
          next[i][0] = prefix;
        }
      }
      final int[] used = new int[mMask];
      for (int i = 0; i < mSize; ++i) {
        final Z[] state = mState[i];
        int n = 0;
        int active = 0;
        for (int mask = 1; mask <= mMask; ++mask) {
          if (state[mask] != null) {
            used[n++] = mask;
            active |= mask;
          }
        }
        if (n != 0) {
          final int start = mRankStart[i];
          for (int j = start; j < mSize; ++j) {
            final long cmp = mComparison == null ? compare(i, j) : mComparison[i][j - start];
            final int lower = (int) (cmp >>> (mWidth - 1));
            if ((lower & active) == 0 || n > 1) {
              final int equal = (int) cmp & mMask;
              final Z[] target = next[j];
              for (int k = 0; k < n; ++k) {
                final int old = used[k];
                if ((old & lower) == 0) {
                  final int mask = old & equal;
                  target[mask] = add(target[mask], state[old]);
                }
              }
            }
          }
        }
      }
      mState = next;
      Z total = Z.ZERO;
      for (final Z[] row : next) {
        for (final Z x : row) {
          total = add(total, x);
        }
      }
      return total;
    }
  }

  /**
   * Count rectangles with the given dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of ordered rectangles
   */
  public Z get(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    final int height = Math.max(rows, columns);
    if (width <= 1) {
      return Z.valueOf(mBase).pow(height);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (height <= counts.size() + 1) {
      return counts.get(height - 2);
    }
    if (mStrip == null || mStrip.mWidth != width) {
      mStrip = mLexicographic ? new LexStrip(width) : new LocalStrip(width);
    }
    while (mStrip.mHeight < height) {
      final Z result = mStrip.step();
      if (++mStrip.mHeight == counts.size() + 2) {
        counts.add(result);
      }
    }
    return counts.get(height - 2);
  }
}
