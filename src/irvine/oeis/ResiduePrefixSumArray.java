package irvine.oeis;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays avoiding specified offsets from prefix sums along selected rays.
 * @author Gregory Morse
 */
public class ResiduePrefixSumArray extends UpperLeftTriangle {

  private final int mModulus;
  private final int[] mOffsets;
  private TwoRayStrip mStrip = null;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param modulus number of residues
   * @param offsets forbidden shifts for west, north, and optionally northwest and northeast
   */
  public ResiduePrefixSumArray(final int offset, final int row, final int col, final int modulus, final int... offsets) {
    super(offset, row, col, -1);
    if (modulus < 2 || modulus > Integer.SIZE || offsets.length < 2 || offsets.length > 4) {
      throw new IllegalArgumentException();
    }
    mModulus = modulus;
    mOffsets = offsets.clone();
    for (final int delta : mOffsets) {
      if (delta < 0 || delta >= modulus) {
        throw new IllegalArgumentException();
      }
    }
    hasRAM(true);
  }

  private static final class Layout {
    private final List<Map<Integer, Integer>> mLines = new ArrayList<>();
    private final ArrayDeque<Integer> mFree = new ArrayDeque<>();
    private final List<int[]> mSteps = new ArrayList<>();
    private int mSize = 0;

    private Layout(final int directions) {
      for (int d = 0; d < directions; ++d) {
        mLines.add(new HashMap<>());
      }
    }

    private void cell(final int i, final int j, final int rows, final int cols) {
      final int[] line = {i, j, i - j, i + j};
      final boolean[] end = {j + 1 == cols, i + 1 == rows, i + 1 == rows || j + 1 == cols, i + 1 == rows || j == 0};
      final int[] step = new int[mLines.size()];
      for (int d = 0; d < step.length; ++d) {
        final Map<Integer, Integer> lines = mLines.get(d);
        final int label = line[d];
        Integer slot = lines.get(label);
        if (slot == null) {
          if (end[d]) {
            step[d] = -1; // No other cell on the line.
            continue;
          }
          slot = mFree.isEmpty() ? mSize++ : mFree.pop();
          lines.put(label, slot);
        }
        step[d] = end[d] ? -slot - 2 : slot;
      }
      // A dying line's slot cannot be reused by another line at this cell.
      for (int d = 0; d < step.length; ++d) {
        if (step[d] < -1) {
          mFree.push(mLines.get(d).remove(line[d]));
        }
      }
      mSteps.add(step);
    }
  }

  private Layout layout(final int rows, final int cols) {
    final Layout layout = new Layout(mOffsets.length);
    if (rows < cols) {
      // The northeast predecessor lies on the same antidiagonal at a smaller row.
      for (int k = 0; k < rows + cols - 1; ++k) {
        for (int i = Math.max(0, k - cols + 1); i <= Math.min(rows - 1, k); ++i) {
          layout.cell(i, k - i, rows, cols);
        }
      }
    } else {
      for (int i = 0; i < rows; ++i) {
        for (int j = 0; j < cols; ++j) {
          layout.cell(i, j, rows, cols);
        }
      }
    }
    return layout;
  }

  private static int slot(final int step) {
    return step >= 0 ? step : -step - 2;
  }

  private final class TwoRayStrip {
    private final int mWidth;
    private final boolean mTranspose;
    private final int mWest;
    private final int mNorth;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[] mCounts;
    private Z[] mNext;

    private TwoRayStrip(final int width, final boolean transpose, final int size) {
      mWidth = width;
      mTranspose = transpose;
      mWest = mOffsets[transpose ? 1 : 0];
      mNorth = mOffsets[transpose ? 0 : 1];
      mCounts = new Z[size];
      mNext = new Z[size];
      mCounts[0] = Z.ONE;
      mTotals.add(Z.ONE);
    }

    private int index(final int base, final int stride, final int difference, final int west) {
      return base + west + stride * ((west + difference) % mModulus);
    }

    private void cell(final int stride) {
      final int block = stride * mModulus;
      for (int upper = 0; upper < mCounts.length; upper += block) {
        for (int base = upper; base < upper + stride; base += mModulus) {
          for (int d = 0; d < mModulus; ++d) {
            Z total = null;
            for (int west = 0; west < mModulus; ++west) {
              final Z count = mCounts[index(base, stride, d, west)];
              if (count != null) {
                total = total == null ? count : total.add(count);
              }
            }
            for (int west = 0; west < mModulus; ++west) {
              mNext[index(base, stride, d, west)] = total;
            }
            if (total != null) {
              // Adding the cell value to both sums preserves d = north - west.
              // Each possible new west sum receives the whole group except
              // for predecessor states whose prohibited value produces it.
              for (int west = 0; west < mModulus; ++west) {
                final Z count = mCounts[index(base, stride, d, west)];
                if (count != null) {
                  final int a = (2 * west + mWest) % mModulus;
                  final int b = (2 * west + d + mNorth) % mModulus;
                  final int p = index(base, stride, d, a);
                  mNext[p] = mNext[p].subtract(count);
                  if (a != b) {
                    final int q = index(base, stride, d, b);
                    mNext[q] = mNext[q].subtract(count);
                  }
                }
              }
              for (int west = 0; west < mModulus; ++west) {
                final int k = index(base, stride, d, west);
                if (mNext[k].isZero()) {
                  mNext[k] = null;
                }
              }
            }
          }
        }
      }
      final Z[] previous = mCounts;
      mCounts = mNext;
      mNext = previous;
    }

    private void row() {
      int stride = mModulus;
      for (int j = 0; j < mWidth; ++j) {
        cell(stride);
        stride *= mModulus;
      }
      Z total = Z.ZERO;
      for (int base = 0; base < mCounts.length; base += mModulus) {
        Z count = mCounts[base];
        for (int west = 1; west < mModulus; ++west) {
          final Z n = mCounts[base + west];
          if (n != null) {
            count = count == null ? n : count.add(n);
            mCounts[base + west] = null;
          }
        }
        mCounts[base] = count;
        if (count != null) {
          total = total.add(count);
        }
      }
      mTotals.add(total);
    }

    private Z count(final int height) {
      while (mTotals.size() <= height) {
        row();
      }
      return mTotals.get(height);
    }
  }

  private Map<String, Z> advance(final Map<String, Z> counts, final int[] step, final char[] digits) {
    final Map<String, Z> next = new HashMap<>();
    for (final Map.Entry<String, Z> entry : counts.entrySet()) {
      final String state = entry.getKey();
      int banned = 0;
      for (int d = 0; d < step.length; ++d) {
        final int k = slot(step[d]);
        final int sum = k < 0 ? 0 : state.charAt(k);
        banned |= 1 << (sum + mOffsets[d]) % mModulus;
      }
      state.getChars(0, digits.length, digits, 0);
      for (int x = 0; x < mModulus; ++x) {
        if ((banned & (1 << x)) == 0) {
          for (final int s : step) {
            final int k = slot(s);
            if (k >= 0) {
              digits[k] = (char) (s < 0 ? 0 : (state.charAt(k) + x) % mModulus);
            }
          }
          next.merge(new String(digits), entry.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    if (mOffsets.length == 2) {
      final int width = Math.min(i, j);
      int size = mModulus;
      for (int k = 0; k < width && size <= 400000; ++k) {
        size *= mModulus;
      }
      if (size <= 400000) {
        final boolean transpose = i < j;
        if (mStrip == null || mStrip.mWidth != width || mStrip.mTranspose != transpose) {
          mStrip = new TwoRayStrip(width, transpose, size);
        }
        return mStrip.count(Math.max(i, j));
      }
      mStrip = null;
    }
    final Layout layout = layout(i, j);
    final char[] digits = new char[layout.mSize];
    final String zero = new String(digits);
    Map<String, Z> counts = Map.of(zero, Z.ONE);
    for (final int[] step : layout.mSteps) {
      counts = advance(counts, step, digits);
    }
    return counts.getOrDefault(zero, Z.ZERO);
  }
}
