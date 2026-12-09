package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts triangles whose entries are between their two neighbors in the row below.
 * @author Gregory Morse
 */
public class IntervalTriangleArray extends UpperLeftTriangle {

  private static final int DENSE_LIMIT = 1800000;

  /** Additional horizontal restrictions. */
  public enum Condition {
    /** No additional restriction. */
    NONE,
    /** Horizontally neighboring entries are unequal. */
    UNEQUAL,
    /** All rows have the same average. */
    SAME_AVERAGE
  }

  private final Condition mCondition;

  /**
   * Construct the array of triangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first triangle side length
   * @param col first maximum entry
   * @param condition additional horizontal restriction
   */
  public IntervalTriangleArray(final int offset, final int row, final int col, final Condition condition) {
    super(offset, row, col, -1);
    mCondition = condition;
    hasRAM(true);
  }

  private void first(final Z[] counts, final long[] last, final int width, final int col,
                     final int left, final int word, final int place) {
    long total = 0;
    for (final long value : last) {
      total += value;
    }
    if (col == width) {
      if (total != 0) {
        counts[word] = Z.valueOf(total);
      }
      return;
    }
    final int q = last.length;
    final long[] next = new long[q];
    long below = 0;
    for (int v = 0; v < q; ++v) {
      if (mCondition != Condition.UNEQUAL || v != left) {
        // The two lower entries straddle v, or one of them equals v.
        Arrays.fill(next, 0, v, total - below);
        next[v] = mCondition == Condition.UNEQUAL ? total - last[v] : total;
        Arrays.fill(next, v + 1, q, below + last[v]);
        first(counts, next, width, col + 1, v, word + v * place, place * q);
      }
      below += last[v];
    }
  }

  private Z dense(final int side, final int q, final int size) {
    Z[] counts = new Z[size];
    final long[] bottom = new long[q];
    Arrays.fill(bottom, 1);
    first(counts, bottom, side - 1, 0, -1, 0, 1);
    for (int lowerWidth = side - 1; lowerWidth > 1; --lowerWidth) {
      int place = 1;
      final int shorter = counts.length / q;
      for (int col = 0; col + 1 < lowerWidth; ++col, place *= q) {
        final boolean last = col + 2 == lowerWidth;
        final Z[] next = new Z[last ? shorter : counts.length];
        final int leftPlace = col == 0 ? 1 : place / q;
        for (int state = 0; state < counts.length; ++state) {
          final Z count = counts[state];
          if (count != null) {
            final int a = state / place % q;
            final int b = state / (q * place) % q;
            final int left = col == 0 || mCondition != Condition.UNEQUAL ? -1 : state / leftPlace % q;
            final int stem = state - a * place;
            for (int v = Math.min(a, b); v <= Math.max(a, b); ++v) {
              if (v != left) {
                final int word = stem + v * place;
                final int key = last ? word % shorter : word;
                next[key] = next[key] == null ? count : next[key].add(count);
              }
            }
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Z count : counts) {
      if (count != null) {
        total = total.add(count);
      }
    }
    return total;
  }

  private static final class State {
    private final int[] mRow;
    private final long mSum;
    private final int mHash;

    private State(final int[] row, final long sum) {
      mRow = row;
      mSum = sum;
      mHash = 31 * Arrays.hashCode(row) + Long.hashCode(sum);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mSum == other.mSum && Arrays.equals(mRow, other.mRow);
    }
  }

  private Z sparse(final int side, final int q, final int mean) {
    Map<State, Z> counts = Map.of(new State(new int[side], 0), Z.ONE);
    for (int width = side; width >= 1; --width) {
      final boolean initial = width == side;
      final long target = (long) width * mean;
      for (int col = 0; col < width; ++col) {
        final boolean last = col + 1 == width;
        final Map<State, Z> next = new HashMap<>();
        for (final Map.Entry<State, Z> entry : counts.entrySet()) {
          final State state = entry.getKey();
          final int[] row = state.mRow;
          final int lo = initial ? 0 : Math.min(row[col], row[col + 1]);
          final int hi = initial ? q - 1 : Math.max(row[col], row[col + 1]);
          final int left = col == 0 || mCondition != Condition.UNEQUAL ? -1 : row[col - 1];
          for (int v = lo; v <= hi; ++v) {
            if (v != left) {
              final long sum = mean < 0 ? 0 : state.mSum + v;
              if (mean < 0 || (sum <= target && sum + (long) (width - col - 1) * (q - 1) >= target)) {
                final int[] after = Arrays.copyOf(row, last ? width : row.length);
                after[col] = v;
                next.merge(new State(after, last ? 0 : sum), entry.getValue(), Z::add);
              }
            }
          }
        }
        counts = next;
      }
    }
    Z total = Z.ZERO;
    for (final Z count : counts.values()) {
      total = total.add(count);
    }
    return total;
  }

  @Override
  public Z matrixElement(final int side, final int maxEntry) {
    if (side == 0) {
      return Z.ONE;
    }
    final int q = Math.addExact(maxEntry, 1);
    if (side == 1) {
      return Z.valueOf(q);
    }
    if (side == 2) {
      if (mCondition == Condition.SAME_AVERAGE) {
        return Z.valueOf(q / 2).square().add(Z.valueOf(q - q / 2).square());
      }
      final Z palette = Z.valueOf(q);
      final Z all = palette.square().add(palette.multiply(q - 1L).multiply(q + 1L).divide(3));
      return mCondition == Condition.UNEQUAL ? all.subtract(palette) : all;
    }
    if (mCondition == Condition.SAME_AVERAGE) {
      Z total = Z.TWO;
      for (int mean = 1; mean <= (q - 1) / 2; ++mean) {
        final Z count = sparse(side, q, mean);
        total = total.add(2 * mean == q - 1 ? count : count.multiply2());
      }
      return q == 1 ? Z.ONE : total;
    }
    int size = 1;
    for (int i = 1; i < side; ++i) {
      if (size > DENSE_LIMIT / q) {
        return sparse(side, q, -1);
      }
      size *= q;
    }
    return dense(side, q, size);
  }
}
