package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts pairs of endofunctions with an invariance constraint under iteration.
 * @author Gregory Morse
 */
public final class EndofunctionPowerPairs {

  private EndofunctionPowerPairs() {
  }

  private static Z[] cyclePermutations(final Z[] weight) {
    final Z[] counts = new Z[weight.length];
    counts[0] = Z.ONE;
    for (int n = 1; n < counts.length; ++n) {
      Z choices = Z.ONE;
      Z total = Z.ZERO;
      // Put the smallest label in a cycle of length d.
      for (int d = 1; d <= n; ++d) {
        if (!weight[d].isZero() && !counts[n - d].isZero()) {
          total = total.add(choices.multiply(weight[d]).multiply(counts[n - d]));
        }
        choices = choices.multiply(n - d);
      }
      counts[n] = total;
    }
    return counts;
  }

  private static Z attachTrees(final Z[] counts, final int n) {
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    final Z size = Z.valueOf(n);
    Z power = size.pow(n - 1);
    for (int j = 1; j <= n; ++j) {
      // Choose j cyclic labels and attach a labeled forest rooted on them.
      total = total.add(choose.multiply(power).multiply(counts[j]));
      if (j < n) {
        choose = choose.multiply(n - j).divide(j);
        power = power.divide(n);
      }
    }
    return total;
  }

  /**
   * Count pairs with f(g^k(i)) = f(i) for every i.
   * @param n number of labels
   * @param k exponent of g
   * @return the number of pairs
   */
  public static Z invariant(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z size = Z.valueOf(n);
    if (k == 0) {
      return size.pow(n).square();
    }
    final Z[] weight = new Z[n + 1];
    for (int d = 1; d <= n; ++d) {
      // Each cycle splits into gcd(d,k) components under g^k.
      weight[d] = size.pow(Functions.GCD.i(d, k));
    }
    return attachTrees(cyclePermutations(weight), n);
  }

  /**
   * Count pairs with g^k(f(i)) = f(i) for every i.
   * @param n number of labels
   * @param k exponent of g
   * @return the number of pairs
   */
  public static Z fixedImage(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(n).pow(n).square();
    }
    final Z[] goodVertices = goodVertices(n, k, false);
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int t = 1; t <= n; ++t) {
      choose = choose.multiply(n - t + 1).divide(t);
      total = total.add(choose.multiply(goodVertices[t]).multiply(Z.valueOf(t).pow(n)));
    }
    return total;
  }

  // Entry t is the number of maps for which one particular t-set,
  // and no other vertices, is fixed by the k-th iterate.
  private static Z[] goodVertices(final int n, final int k, final boolean permutations) {
    final Z[] counts = new Z[n + 1];
    if (k == 0 || n == 0) {
      Arrays.fill(counts, Z.ZERO);
      counts[n] = permutations ? Functions.FACTORIAL.z(n) : Z.valueOf(n).pow(n);
      return counts;
    }
    final Z[] good = new Z[n + 1];
    final Z[] bad = new Z[n + 1];
    for (int d = 1; d <= n; ++d) {
      good[d] = k % d == 0 ? Z.ONE : Z.ZERO;
      bad[d] = Z.ONE.subtract(good[d]);
    }
    final Z[] validCycles = cyclePermutations(good);
    final Z[] otherCycles = cyclePermutations(bad);
    if (permutations) {
      for (int t = 0; t <= n; ++t) {
        counts[t] = validCycles[t].multiply(otherCycles[n - t]);
      }
      return counts;
    }
    final Z[] forest = new Z[n + 1];
    forest[0] = Z.ZERO;
    forest[n] = Z.ONE;
    Z power = Z.ONE;
    for (int j = n - 1; j > 0; --j) {
      forest[j] = power.multiply(j);
      power = power.multiply(n);
    }
    for (int t = 0; t <= n; ++t) {
      Z total = Z.ZERO;
      Z choose = Z.ONE;
      for (int r = 0; r <= n - t; ++r) {
        if (!otherCycles[r].isZero()) {
          total = total.add(choose.multiply(otherCycles[r]).multiply(forest[t + r]));
        }
        choose = choose.multiply(n - t - r).divide(r + 1);
      }
      counts[t] = validCycles[t].multiply(total);
    }
    return counts;
  }

  /**
   * Count maps whose k-th iterate fixes each member of a specified subset.
   * @param n number of labels
   * @param k exponent of the endofunction
   * @param marked size of the specified subset
   * @param permutations whether only permutations are permitted
   * @return the number of maps
   */
  public static Z fixesSubset(final int n, final int k, final int marked, final boolean permutations) {
    return fixesSubset(goodVertices(n, k, permutations), marked);
  }

  private static Z fixesSubset(final Z[] goodVertices, final int marked) {
    final int n = goodVertices.length - 1;
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (int t = marked; t <= n; ++t) {
      total = total.add(choose.multiply(goodVertices[t]));
      choose = choose.multiply(n - t).divide(t - marked + 1);
    }
    return total;
  }

  /**
   * Count endofunctions for all sizes of the specified subset at once.
   * @param n number of labels
   * @param k exponent of the endofunction
   * @return the counts for subset sizes 0 through n
   */
  public static Z[] subsetRow(final int n, final int k) {
    final Z[] goodVertices = goodVertices(n, k, false);
    final Z[] counts = new Z[n + 1];
    counts[0] = Z.valueOf(n).pow(n);
    for (int j = 1; j <= n; ++j) {
      counts[j] = fixesSubset(goodVertices, j);
    }
    return counts;
  }
}
