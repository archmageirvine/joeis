package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Counts arrays avoiding complementary shifted triples in the two directions.
 * @author Gregory Morse
 */
public final class ShiftedTripleGrid {

  private static final int BITS = 63;
  private final int mAlphabet;
  private final int mStates;
  private final int[][] mMoves;
  private final int[][] mJoint;
  private final Map<Integer, Strip> mStrips = new HashMap<>();
  private final List<Z> mLines = new ArrayList<>();
  private Z[] mLineWeights;

  /**
   * Define the alphabet and forbidden patterns.
   * @param alphabet number of symbols, starting at zero
   * @param repeatedFirst forbid (z+1,z+1,z) in rows, or (z,z+1,z) if false
   */
  public ShiftedTripleGrid(final int alphabet, final boolean repeatedFirst) {
    mAlphabet = alphabet;
    final Map<String, Integer> prefixes = new HashMap<>();
    final List<String> forbidden = new ArrayList<>();
    prefixes.put("", 0);
    for (int z = 0; z + 1 < alphabet; ++z) {
      final char a = (char) ('0' + z);
      final char b = (char) (a + 1);
      final String word = new String(new char[] {repeatedFirst ? b : a, b, a});
      forbidden.add(word);
      for (int len = 1; len < 3; ++len) {
        prefixes.computeIfAbsent(word.substring(0, len), s -> prefixes.size());
      }
    }
    mStates = prefixes.size();
    mMoves = new int[mStates][alphabet];
    for (final Map.Entry<String, Integer> entry : prefixes.entrySet()) {
      for (int q = 0; q < alphabet; ++q) {
        String ending = entry.getKey() + (char) ('0' + q);
        if (forbidden.contains(ending)) {
          mMoves[entry.getValue()][q] = -1;
        } else {
          while (!prefixes.containsKey(ending)) {
            ending = ending.substring(1);
          }
          mMoves[entry.getValue()][q] = prefixes.get(ending);
        }
      }
    }
    mJoint = new int[mStates * mStates][];
    for (int v = 0; v < mStates; ++v) {
      for (int h = 0; h < mStates; ++h) {
        final int[] options = new int[alphabet];
        int used = 0;
        for (int q = 0; q < alphabet; ++q) {
          final int a = mMoves[h][q];
          final int b = mMoves[v][alphabet - 1 - q];
          if (a >= 0 && b >= 0) {
            options[used++] = b * mStates + a;
          }
        }
        mJoint[v * mStates + h] = Arrays.copyOf(options, used);
      }
    }
    mLineWeights = new Z[mStates];
    Arrays.fill(mLineWeights, Z.ZERO);
    mLineWeights[0] = Z.ONE;
    mLines.add(Z.ONE);
  }

  private Z line(final int length) {
    while (length >= mLines.size()) {
      final Z[] next = new Z[mStates];
      Arrays.fill(next, Z.ZERO);
      for (int s = 0; s < mStates; ++s) {
        for (final int b : mMoves[s]) {
          if (b >= 0) {
            next[b] = next[b].add(mLineWeights[s]);
          }
        }
      }
      Z total = Z.ZERO;
      for (final Z value : next) {
        total = total.add(value);
      }
      mLineWeights = next;
      mLines.add(total);
    }
    return mLines.get(length);
  }

  private static void add(final long[] to, final int k, final long[] from, final int j, final int limbs) {
    long carry = 0;
    for (int l = 0; l < limbs; ++l) {
      final long sum = to[k + l] + from[j + l] + carry;
      to[k + l] = sum & Long.MAX_VALUE;
      carry = sum >>> BITS;
    }
  }

  private final class Strip {
    private final int mWidth;
    private final int mSize;
    private final List<Z> mTotals = new ArrayList<>();
    private int mLimbs = 1;
    private long[] mWeight;

    private Strip(final int width) {
      mWidth = width;
      mSize = Z.valueOf(mStates).pow(width).intValueExact();
      mWeight = new long[mSize];
      mWeight[0] = 1;
      mTotals.add(Z.ONE);
    }

    private void update(final long[] work, final int stride, final long[] in,
                        final int[] shifts, final int limbs) {
      final int rowStride = mStates * limbs;
      for (int outer = 0; outer < work.length; outer += mStates * stride) {
        for (int base = outer; base < outer + stride; base += rowStride) {
          // All other vertical digits are fixed in this fiber.
          for (int v = 0, pos = base; v < mStates; ++v, pos += stride) {
            System.arraycopy(work, pos, in, v * rowStride, rowStride);
            Arrays.fill(work, pos, pos + rowStride, 0);
          }
          for (int s = 0, at = 0; s < mJoint.length; ++s, at += limbs) {
            int j = at;
            while (j < at + limbs && in[j] == 0) {
              ++j;
            }
            if (j < at + limbs) {
              for (final int dest : mJoint[s]) {
                add(work, base + shifts[dest], in, at, limbs);
              }
            }
          }
        }
      }
    }

    private Z extend(final int limbs, final long[] work) {
      Arrays.fill(work, 0);
      final int rowStride = mStates * limbs;
      for (int j = 0; j < mSize; ++j) {
        System.arraycopy(mWeight, j * mLimbs, work, j * rowStride, mLimbs);
      }
      final long[] in = new long[mJoint.length * limbs];
      final int[] shifts = new int[mJoint.length];
      for (int col = 0, stride = rowStride; col < mWidth; ++col, stride *= mStates) {
        for (int j = 0; j < shifts.length; ++j) {
          shifts[j] = (j / mStates) * stride + (j % mStates) * limbs;
        }
        update(work, stride, in, shifts, limbs);
      }
      mWeight = new long[mSize * limbs];
      final long[] total = new long[limbs];
      for (int j = 0; j < mSize; ++j) {
        for (int h = 0; h < mStates; ++h) {
          add(mWeight, j * limbs, work, (j * mStates + h) * limbs, limbs);
        }
        add(total, 0, mWeight, j * limbs, limbs);
      }
      mLimbs = limbs;
      Z sum = Z.ZERO;
      for (int j = limbs - 1; j >= 0; --j) {
        sum = sum.shiftLeft(BITS).add(total[j]);
      }
      return sum;
    }

    private Z count(final int height) {
      if (height >= mTotals.size()) {
        final int bitsPerCell = Integer.SIZE - Integer.numberOfLeadingZeros(mAlphabet - 1);
        final int limbs = Math.toIntExact((long) height * mWidth * bitsPerCell / BITS + 1);
        final long[] work = new long[Math.multiplyExact(Math.multiplyExact(mSize, mStates), limbs)];
        while (height >= mTotals.size()) {
          mTotals.add(extend(limbs, work));
        }
      }
      return mTotals.get(height);
    }
  }

  /**
   * Count rectangles with positive dimensions.
   * @param rows number of rows
   * @param cols number of columns
   * @return the number of grids
   */
  public Z rectangle(final int rows, final int cols) {
    // Transposition followed by color complementation preserves the rules.
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    if (width < 3) {
      return line(height).pow(width);
    }
    return mStrips.computeIfAbsent(width, Strip::new).count(height);
  }

  /**
   * Count squares.
   * @param n side length
   * @return the number of grids
   */
  public Z square(final long n) {
    final int side = Math.toIntExact(n);
    return rectangle(side, side);
  }

  /**
   * Select one fixed column of the rectangle array.
   * @param width number of columns
   * @return the rectangle count as a function of its height
   */
  public Function<Long, Z> column(final int width) {
    return n -> rectangle(Math.toIntExact(n), width);
  }
}
