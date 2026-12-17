package irvine.oeis.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangles without adjacent mirror-image two by two blocks, normalized
 * by fixing the top left two by two block. All equality tests are between
 * cells two steps apart, so the four parity classes can be relabeled independently.
 * @author Gregory Morse
 */
public class NonreflectingBlockArray extends UpperLeftTriangle {

  private final int mQ;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array.
   * @param alphabet number of colors
   */
  public NonreflectingBlockArray(final int alphabet) {
    super(1, 2, 2, -1);
    mQ = alphabet;
    hasRAM(true);
  }

  private final class Strip extends MemorySequence {

    private final int[] mEqual;
    private final int[][] mWays;
    private Z[][] mCounts;
    private boolean mFirst = true;

    private Strip(final int width) {
      super(2);
      final Map<Integer, Integer> index = new HashMap<>();
      final List<int[]> rows = new ArrayList<>();
      final int size = Z.valueOf(mQ).pow(width).intValueExact();
      final int[] orbit = new int[size];
      final int[] word = new int[width];
      for (int r = 0; r < size; ++r) {
        final int[][] labels = new int[2][mQ];
        final int[] used = new int[2];
        int code = 0;
        int t = r;
        for (int j = 0; j < width; ++j, t /= mQ) {
          final int x = t % mQ;
          final int parity = j & 1;
          if (labels[parity][x] == 0) {
            labels[parity][x] = ++used[parity];
          }
          word[j] = labels[parity][x] - 1;
          code = code * mQ + word[j];
        }
        if (!index.containsKey(code)) {
          index.put(code, rows.size());
          rows.add(word.clone());
        }
        orbit[r] = index.get(code);
      }
      final int count = rows.size();
      mEqual = new int[count];
      mWays = new int[count][count];
      final int[] initial = new int[count];
      for (int i = 0; i < count; ++i) {
        final int[] row = rows.get(i);
        for (int j = 2; j < width; ++j) {
          if (row[j] == row[j - 2]) {
            mEqual[i] |= 1 << (j - 2);
          }
        }
        // Two successive matches with the row two steps back give a reflection.
        for (int r = 0; r < size; ++r) {
          if (i == 0 && r % (mQ * mQ) == 0) {
            ++initial[orbit[r]];
          }
          if (compatible(row, r)) {
            ++mWays[i][orbit[r]];
          }
        }
      }
      mCounts = new Z[count][count];
      for (int i = 0; i < count; ++i) {
        for (int j = 0; j < count; ++j) {
          if ((mEqual[i] & mEqual[j]) == 0) {
            mCounts[i][j] = Z.valueOf((long) initial[i] * initial[j]);
          }
        }
      }
    }

    private boolean compatible(final int[] row, final int r) {
      boolean match = false;
      int t = r;
      for (final int value : row) {
        final boolean equal = value == t % mQ;
        if (match && equal) {
          return false;
        }
        match = equal;
        t /= mQ;
      }
      return true;
    }

    @Override
    protected Z computeNext() {
      if (mFirst) {
        mFirst = false;
      } else {
        final int count = mEqual.length;
        final Z[][] next = new Z[count][count];
        for (int i = 0; i < count; ++i) {
          for (int j = 0; j < count; ++j) {
            final Z weight = mCounts[i][j];
            if (weight != null) {
              for (int k = 0; k < count; ++k) {
                if (mWays[i][k] != 0 && (mEqual[j] & mEqual[k]) == 0) {
                  final Z add = weight.multiply(mWays[i][k]);
                  next[j][k] = next[j][k] == null ? add : next[j][k].add(add);
                }
              }
            }
          }
        }
        mCounts = next;
      }
      Z total = Z.ZERO;
      for (final Z[] row : mCounts) {
        for (final Z value : row) {
          if (value != null) {
            total = total.add(value);
          }
        }
      }
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mStrips.computeIfAbsent(Math.min(n, k), Strip::new).a(Math.max(n, k));
  }
}
