package irvine.oeis;

import java.util.function.IntFunction;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.NecklaceOrbits;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a226.A226874;
import irvine.oeis.triangle.DirectArray;

/**
 * Counts bracelets whose color multiplicities are positive and in nonincreasing order.
 * @author Gregory Morse
 */
public final class SortedColorBracelets {

  private final DirectArray mWords = new A226874();
  private final MemoryFunctionInt2<Z> mTotals = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int least) {
      if (n == 0) {
        return Z.ONE;
      }
      if (n < least) {
        return Z.ZERO;
      }
      Z count = Z.ONE; // The profile consisting of the single part n.
      for (int j = least; j <= n / 2; ++j) {
        count = count.add(Binomial.binomial(n, j).multiply(get(n - j, j)));
      }
      return count;
    }
  };

  private Z words(final int n, final int k) {
    if (k < 0 || k > n) {
      return Z.ZERO;
    }
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    if (k == 1) {
      return Z.ONE;
    }
    if (k == 2) {
      return Z.ONE.shiftLeft(n).add((n & 1) == 0 ? Binomial.binomial(n, n / 2) : Z.ZERO).divide2().subtract(1);
    }
    return mWords.a(n, k);
  }

  private static Z count(final int n, final IntFunction<Z> words, final IntFunction<Z> oneFewer,
                         final IntFunction<Z> twoFewer) {
    final int r = n / 2;
    if ((n & 1) == 1) {
      // Remove the color at the fixed bead, and choose the pairs in that color.
      Z vertex = Z.ZERO;
      for (int j = 0; j <= r; ++j) {
        vertex = vertex.add(Binomial.binomial(r, j).multiply(oneFewer.apply(r - j)));
      }
      return NecklaceOrbits.bracelets(n, words, vertex, Z.ZERO);
    }
    final Z edge = words.apply(r);
    // Both fixed beads having the same color contributes another edge count.
    // Otherwise, order the two colors by paired multiplicity, then count both orientations.
    Z vertex = edge;
    for (int j = 0; j < r; ++j) {
      final Z ways = Z.ONE.shiftLeft(j).add((j & 1) == 0 ? Binomial.binomial(j, j / 2) : Z.ZERO);
      vertex = vertex.add(Binomial.binomial(r - 1, j).multiply(ways).multiply(twoFewer.apply(r - 1 - j)));
    }
    return NecklaceOrbits.bracelets(n, words, vertex, edge);
  }

  /**
   * Count bracelets with exactly the specified number of colors.
   * @param n number of beads
   * @param k number of distinct colors
   * @return count with the colors ordered by multiplicity
   */
  public Z exactly(final int n, final int k) {
    return count(n, d -> words(d, k), d -> words(d, k - 1), d -> words(d, k - 2));
  }

  /**
   * Count bracelets over all positive profile lengths.
   * @param n number of beads
   * @return count with the colors ordered by multiplicity
   */
  public Z total(final int n) {
    final IntFunction<Z> weights = d -> mTotals.get(d, 1);
    return count(n, weights, weights, weights);
  }
}
