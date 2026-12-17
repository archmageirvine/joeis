package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * Three-cell line sums with few admissible three-row strips.
 * Each strip is a transition from its first two rows to its last two.
 * @author Gregory Morse
 */
public class SparseLineSumArray extends UpperLeftTriangle {

  private final int mQ;
  private final int mSize;
  private final int[][] mNext;
  private final int[][] mTranspose;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Count rectangles with two extra rows and columns.
   * @param q number of symbols starting at zero
   * @param horizontal mask of allowed horizontal sums
   * @param vertical mask of allowed vertical sums
   * @param diagonal mask of allowed diagonal sums
   * @param anti mask of allowed antidiagonal sums
   */
  public SparseLineSumArray(final int q, final int horizontal, final int vertical, final int diagonal, final int anti) {
    super(1);
    hasRAM(true);
    mQ = q;
    mSize = q * q * q;
    mNext = followers(horizontal, vertical, diagonal, anti);
    mTranspose = horizontal == vertical ? mNext : followers(vertical, horizontal, diagonal, anti);
  }

  private static boolean allowed(final int mask, final int sum) {
    return (mask & (1 << sum)) != 0;
  }

  // Encode each column of height three with the top digit least significant.
  private int[][] followers(final int horizontal, final int vertical, final int diagonal, final int anti) {
    final int[][] result = new int[mSize * mSize][];
    final boolean[] legal = new boolean[mSize];
    final int q2 = mQ * mQ;
    for (int c = 0; c < mSize; ++c) {
      legal[c] = allowed(vertical, c % mQ + c / mQ % mQ + c / q2);
    }
    final int[] list = new int[mSize];
    for (int a = 0; a < mSize; ++a) {
      for (int b = 0; b < mSize; ++b) {
        if (legal[a] && legal[b]) {
          int len = 0;
          for (int c = 0; c < mSize; ++c) {
            if (legal[c] && allowed(horizontal, a % mQ + b % mQ + c % mQ)
              && allowed(horizontal, a / mQ % mQ + b / mQ % mQ + c / mQ % mQ)
              && allowed(horizontal, a / q2 + b / q2 + c / q2)
              && allowed(diagonal, a % mQ + b / mQ % mQ + c / q2)
              && allowed(anti, a / q2 + b / mQ % mQ + c % mQ)) {
              list[len++] = c;
            }
          }
          if (len > 0) {
            result[a * mSize + b] = Arrays.copyOf(list, len);
          }
        }
      }
    }
    return result;
  }

  private final class Strip extends MemorySequence {
    private final DynamicIntArray mFrom = new DynamicIntArray();
    private final DynamicIntArray mTo = new DynamicIntArray();
    private int mEdges;
    private Z[] mCounts;

    private Strip(final int width, final int[][] next) {
      super(3);
      final Map<String, Integer> ids = new HashMap<>();
      final char[] first = new char[width];
      final char[] last = new char[width];
      for (int ab = 0; ab < next.length; ++ab) {
        if (next[ab] != null) {
          first[0] = (char) (ab / mSize % (mQ * mQ));
          last[0] = (char) (ab / mSize / mQ);
          extend(next, ids, first, last, 1, ab);
        }
      }
      mCounts = new Z[ids.size()];
      Arrays.fill(mCounts, Z.ONE);
    }

    private void extend(final int[][] next, final Map<String, Integer> ids, final char[] first, final char[] last, final int j, final int ab) {
      final int b = ab % mSize;
      first[j] = (char) (b % (mQ * mQ));
      last[j] = (char) (b / mQ);
      if (j + 1 == first.length) {
        mFrom.set(mEdges, ids.computeIfAbsent(new String(first), k -> ids.size()));
        mTo.set(mEdges, ids.computeIfAbsent(new String(last), k -> ids.size()));
        ++mEdges;
      } else if (next[ab] != null) {
        for (final int c : next[ab]) {
          extend(next, ids, first, last, j + 1, b * mSize + c);
        }
      }
    }

    @Override
    protected Z computeNext() {
      final Z[] counts = new Z[mCounts.length];
      Z total = Z.ZERO;
      for (int i = 0; i < mEdges; ++i) {
        final Z v = mCounts[mFrom.get(i)];
        if (v != null) {
          final int t = mTo.get(i);
          counts[t] = counts[t] == null ? v : counts[t].add(v);
          total = total.add(v);
        }
      }
      mCounts = counts;
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k) + 2;
    final boolean transpose = k > n && mNext != mTranspose;
    return mStrips.computeIfAbsent(transpose ? -width : width, w -> new Strip(width, transpose ? mTranspose : mNext)).a(Math.max(n, k) + 2);
  }
}
