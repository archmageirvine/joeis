package irvine.oeis.tree;

import irvine.math.MemoryFunction1;
import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Heights attained by binary search trees built from labeled permutations.
 * @author Gregory Morse
 */
public final class BinarySearchTreeHeights {

  private final MemoryFunction1<Z[]> mBinomial = new MemoryFunction1<>() {
    @Override
    protected Z[] compute(final int n) {
      final Z[] row = new Z[n / 2 + 1];
      row[0] = Z.ONE;
      for (int k = 1; k < row.length; ++k) {
        row[k] = row[k - 1].multiply(n - k + 1).divide(k);
      }
      return row;
    }
  };
  private final MemoryFunctionInt2<Z> mBounded = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int h) {
      if (h >= n) {
        return permutations(n);
      }
      if (h < Integer.SIZE - Integer.numberOfLeadingZeros(n)) {
        return Z.ZERO;
      }
      final int remaining = n - 1;
      final int max = h >= Integer.SIZE ? remaining : (1 << (h - 1)) - 1;
      final Z[] choices = mBinomial.get(remaining);
      Z total = Z.ZERO;
      // The first key determines the root. Interleave the earlier orders
      // of the two subtrees without changing the order within either side.
      for (int j = Math.max(0, remaining - max); j <= remaining / 2; ++j) {
        Z term = get(j, h - 1).multiply(get(remaining - j, h - 1)).multiply(choices[j]);
        if (j != remaining - j) {
          term = term.multiply2();
        }
        total = total.add(term);
      }
      return total;
    }
  };

  /**
   * Number of permutations that produce a particular height.
   * @param n number of keys
   * @param height number of vertices on the longest root-to-leaf path
   * @return the number of permutations
   */
  public Z exact(final int n, final int height) {
    return mBounded.get(n, height).subtract(mBounded.get(n, height - 1));
  }

  /**
   * Total height, summed over all permutations of a given number of keys.
   * @param n number of keys
   * @return the total height
   */
  public Z totalHeight(final int n) {
    final Z permutations = permutations(n);
    final int minimum = Integer.SIZE - Integer.numberOfLeadingZeros(n);
    Z total = permutations.multiply(minimum);
    for (int h = minimum; h < n; ++h) {
      total = total.add(permutations.subtract(mBounded.get(n, h)));
    }
    return total;
  }

  /**
   * Sum over all possible key counts for a given height.
   * @param height tree height
   * @param weighted whether to weight a permutation by its length
   * @return the sum over that height
   */
  public Z columnSum(final int height, final boolean weighted) {
    final int max = Z.ONE.shiftLeft(height).subtract(1).intValueExact();
    Z sum = Z.ZERO;
    for (int n = height; n <= max; ++n) {
      final Z term = exact(n, height);
      sum = sum.add(weighted ? term.multiply(n) : term);
    }
    return sum;
  }

  /**
   * Number of permutations of the keys.
   * @param n number of keys
   * @return n factorial
   */
  public Z permutations(final int n) {
    return Functions.FACTORIAL.z(n);
  }
}
