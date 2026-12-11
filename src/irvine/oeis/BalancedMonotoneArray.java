package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts row- and column-monotone arrays whose symbol multiplicities differ by at most one.
 * @author Gregory Morse
 */
public class BalancedMonotoneArray extends UpperLeftTriangle {

  private final int mAlphabet;

  /**
   * Construct the array with both dimensions starting at 1.
   * @param alphabet number of symbols
   */
  protected BalancedMonotoneArray(final int alphabet) {
    super(1);
    mAlphabet = alphabet;
  }

  private static final class Chains {
    private final int mSmall;
    private final int mLarge;
    private final int mBase;
    private final int mBits;
    private final List<Map<Z, Z>> mCache = new ArrayList<>();

    private Chains(final int small, final int large, final int alphabet) {
      mSmall = small;
      mLarge = large;
      final int cells = Math.multiplyExact(small, large);
      mBase = cells / alphabet;
      mBits = Integer.SIZE - Integer.numberOfLeadingZeros(large);
      for (int k = 0; k <= alphabet; ++k) {
        mCache.add(new HashMap<>());
      }
    }

    private Z predecessors(final int levels, final int area, final int[] outer, final int[] inner,
                           final int row, final int remaining, final int bound, final Z key) {
      if (remaining == 0) {
        Arrays.fill(inner, row, inner.length, 0);
        return chains(levels, area, inner, key.shiftLeft(mBits * (inner.length - row)));
      }
      final int max = Math.min(remaining, Math.min(outer[row], bound));
      final int min = 1 + (remaining - 1) / (outer.length - row);
      Z count = Z.ZERO;
      for (int v = max; v >= min; --v) {
        int capacity = 0;
        for (int r = row; r < outer.length; ++r) {
          capacity += Math.min(v, outer[r]);
        }
        if (capacity < remaining) {
          break;
        }
        inner[row] = v;
        count = count.add(predecessors(levels, area, outer, inner, row + 1, remaining - v,
            v, key.shiftLeft(mBits).add(v)));
      }
      return count;
    }

    private Z chains(final int levels, final int area, final int[] outer, final Z key) {
      if (levels == 1) {
        return Z.ONE;
      }
      final Map<Z, Z> cache = mCache.get(levels);
      final Z previous = cache.get(key);
      if (previous != null) {
        return previous;
      }
      // The cells at each threshold are a Ferrers diagram nested in the next.
      // A layer removes either the floor or the ceiling of the average multiplicity.
      final int extra = area - levels * mBase;
      final int[] inner = new int[mSmall];
      Z count = Z.ZERO;
      if (extra < levels) {
        final int r = area - mBase;
        count = predecessors(levels - 1, r, outer, inner, 0, r, mLarge, Z.ZERO);
      }
      if (extra > 0) {
        final int r = area - mBase - 1;
        count = count.add(predecessors(levels - 1, r, outer, inner, 0, r, mLarge, Z.ZERO));
      }
      cache.put(key, count);
      return count;
    }

    private Z count(final int alphabet) {
      final int[] full = new int[mSmall];
      Arrays.fill(full, mLarge);
      return chains(alphabet, mSmall * mLarge, full, Z.ZERO);
    }
  }

  /**
   * Count arrays of the prescribed dimensions and alphabet size.
   * @param rows number of rows
   * @param columns number of columns
   * @param alphabet number of symbols
   * @return the number of arrays
   */
  public static Z count(final int rows, final int columns, final int alphabet) {
    final int lower = Math.min(rows, columns);
    final int upper = Math.max(rows, columns);
    if (lower == 0 || alphabet == 1) {
      return Z.ONE;
    }
    if (lower == 1) {
      return Functions.BINOMIAL.z(alphabet, upper % alphabet);
    }
    return new Chains(lower, upper, alphabet).count(alphabet);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return count(n, k, mAlphabet);
  }
}
