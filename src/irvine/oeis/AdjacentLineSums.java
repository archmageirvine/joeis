package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangles with restrictions on successive row and column sums.
 * @author Gregory Morse
 */
public class AdjacentLineSums extends UpperLeftTriangle {

  /** Conditions on the row and column sums. */
  public enum Rule {
    /** All row sums equal, adjacent column sums unequal. */
    EQUAL_ROWS,
    /** Adjacent sums unequal in both directions. */
    UNEQUAL,
    /** Nondecreasing in both directions. */
    NONDECREASING
  }

  private final Rule mRule;
  private final int mMax;
  private final Map<Integer, MemorySequence> mStrips = new HashMap<>();

  /**
   * Construct the array by antidiagonals.
   * @param rule restriction on the sums
   * @param max largest allowed entry, starting at zero
   */
  public AdjacentLineSums(final Rule rule, final int max) {
    super(1);
    hasRAM(true);
    mRule = rule;
    mMax = max;
  }

  // Partial sums in the short dimension, up to permutation and translation.
  private static final class Profile {
    private final int[] mValues;

    private Profile(final int[] values) {
      mValues = values;
    }

    private Profile extend(final int[] line) {
      final int[] values = new int[line.length];
      for (int i = 0; i < line.length; ++i) {
        values[i] = mValues[i] + line[i];
      }
      Arrays.sort(values);
      for (int i = values.length - 1; i >= 0; --i) {
        values[i] -= values[0];
      }
      return new Profile(values);
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof Profile && Arrays.equals(mValues, ((Profile) obj).mValues);
    }

    @Override
    public int hashCode() {
      return Arrays.hashCode(mValues);
    }
  }

  // Count permutations of labeled columns that separate equal sums.
  private static Z orders(final int[] counts, final int last, final int remaining) {
    if (remaining == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int i = 0; i < counts.length; ++i) {
      if (i != last && counts[i] > 0) {
        --counts[i];
        final Z ways = orders(counts, i, remaining - 1);
        ++counts[i];
        total = total.add(ways.multiply(counts[i]));
      }
    }
    return total;
  }

  private final class Strip extends MemorySequence {
    private final boolean mByRows;
    private final int mWidth;
    private final List<List<int[]>> mLines = new ArrayList<>();
    private final Map<Profile, Z> mOrders = new HashMap<>();
    private final Profile mZero;
    private boolean mFirst = true;
    private Map<Profile, Z[]> mStates = new HashMap<>();

    private Strip(final int width, final boolean byRows) {
      super(1);
      mWidth = width;
      mByRows = byRows;
      mZero = new Profile(new int[width]);
      for (int s = 0; s <= width * mMax; ++s) {
        mLines.add(new ArrayList<>());
      }
      generate(new int[width], 0, 0);
      mStates.put(mZero, new Z[mLines.size()]);
    }

    private void generate(final int[] line, final int pos, final int sum) {
      if (pos == mWidth) {
        mLines.get(sum).add(line.clone());
      } else {
        for (int x = 0; x <= mMax; ++x) {
          line[pos] = x;
          generate(line, pos + 1, sum + x);
        }
      }
    }

    private Z ordersFor(final Profile profile) {
      final int[] counts = new int[mWidth];
      int j = 0;
      for (int i = 0; i < mWidth; ++i) {
        if (i > 0 && profile.mValues[i] != profile.mValues[i - 1]) {
          ++j;
        }
        ++counts[j];
      }
      if (mRule == Rule.NONDECREASING) {
        // Sorting is unique except for permutations within each tie.
        Z result = Z.ONE;
        for (final int count : counts) {
          result = result.multiply(Functions.FACTORIAL.z(count));
        }
        return result;
      }
      Arrays.sort(counts);
      return mOrders.computeIfAbsent(new Profile(counts), k -> orders(counts.clone(), -1, mWidth));
    }

    private Z sum(final Z[] counts) {
      Z total = Z.ZERO;
      if (counts != null) {
        for (final Z count : counts) {
          if (count != null) {
            total = total.add(count);
          }
        }
      }
      return total;
    }

    @Override
    protected Z computeNext() {
      final Map<Profile, Z[]> next = new HashMap<>();
      for (final Map.Entry<Profile, Z[]> e : mStates.entrySet()) {
        final Z[] counts = e.getValue();
        final Z total = sum(counts);
        Z prefix = Z.ZERO;
        for (int s = 0; s < counts.length; ++s) {
          final Z same = counts[s] == null ? Z.ZERO : counts[s];
          prefix = prefix.add(same);
          final Z ways;
          if (mFirst) {
            ways = Z.ONE;
          } else if (mRule == Rule.NONDECREASING) {
            ways = prefix;
          } else if (mByRows && mRule == Rule.EQUAL_ROWS) {
            ways = same;
          } else {
            ways = total.subtract(same);
          }
          if (!ways.isZero()) {
            for (final int[] line : mLines.get(s)) {
              final Profile key = e.getKey().extend(line);
              final Z[] dest = next.computeIfAbsent(key, k -> new Z[counts.length]);
              dest[s] = dest[s] == null ? ways : dest[s].add(ways);
            }
          }
        }
      }
      mFirst = false;
      mStates = next;
      if (!mByRows && mRule == Rule.EQUAL_ROWS) {
        return sum(next.get(mZero));
      }
      // Permuting the short dimension preserves the line sums just
      // tested. Average over those permutations to impose the other rule.
      Z total = Z.ZERO;
      for (final Map.Entry<Profile, Z[]> e : next.entrySet()) {
        total = total.add(sum(e.getValue()).multiply(ordersFor(e.getKey())));
      }
      return total.divide(Functions.FACTORIAL.z(mWidth));
    }
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int key = rows >= cols ? cols : -rows;
    return mStrips.computeIfAbsent(key, k -> new Strip(Math.abs(k), k > 0)).a(Math.max(rows, cols));
  }
}
