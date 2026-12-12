package irvine.math.group;

import java.util.Arrays;
import java.util.function.IntFunction;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Necklaces with adjacent label restrictions or with zero total label sum.
 * @author Gregory Morse
 */
public final class NecklaceCounts {

  private NecklaceCounts() {
  }

  private static Z[] walkStep(final Z[] row, final boolean allowEqual) {
    final Z[] next = new Z[row.length];
    for (int j = 0; j < next.length; ++j) {
      Z v = allowEqual ? row[j] : Z.ZERO;
      if (j > 0) {
        v = v.add(row[j - 1]);
      }
      if (j + 1 < next.length) {
        v = v.add(row[j + 1]);
      }
      next[j] = v;
    }
    return next;
  }

  private static Z closedWalks(final int d, final int k, final boolean allowEqual) {
    if (!allowEqual && (d & 1) != 0) {
      return Z.ZERO;
    }
    Z result = Z.ZERO;
    for (int j = 0; j < (k + 1) / 2; ++j) {
      Z[] row = new Z[k];
      Arrays.fill(row, Z.ZERO);
      row[j] = Z.ONE;
      for (int i = 0; i < d; ++i) {
        row = walkStep(row, allowEqual);
      }
      result = result.add(2 * j + 1 == k ? row[j] : row[j].multiply2());
    }
    return result;
  }

  private static Z paths(final int edges, final int k, final boolean allowEqual) {
    Z[] row = new Z[k];
    Arrays.fill(row, Z.ONE);
    for (int i = 0; i < edges; ++i) {
      row = walkStep(row, allowEqual);
    }
    Z result = Z.ZERO;
    for (final Z v : row) {
      result = result.add(v);
    }
    return result;
  }

  /**
   * Count orbits on labels 1 through k, with adjacent labels differing by one or at most one.
   * @param n number of beads
   * @param k maximum label
   * @param allowEqual whether equal adjacent labels are permitted
   * @param reversal whether reflections are included
   * @return orbit count
   */
  public static Z neighborWalks(final int n, final int k, final boolean allowEqual, final boolean reversal) {
    final IntFunction<Z> cycles = d -> closedWalks(d, k, allowEqual);
    if (!reversal) {
      return NecklaceOrbits.necklaces(n, cycles);
    }
    final Z vertex = (n & 1) == 0 || allowEqual ? paths(n / 2, k, allowEqual) : Z.ZERO;
    final Z edge = (n & 1) == 0 && allowEqual ? paths(n / 2 - 1, k, true) : Z.ZERO;
    return NecklaceOrbits.bracelets(n, cycles, vertex, edge);
  }

  private static Z wordSum(final int n, final int k, final int sum) {
    if (n == 0) {
      return sum == 0 ? Z.ONE : Z.ZERO;
    }
    // Enumerate the coefficient nearest the low-degree end, by sign symmetry.
    final long target = (long) n * k - Math.abs(sum);
    final long stride = 2L * k + 1;
    Z result = Z.ZERO;
    for (int j = 0; stride * j <= target; ++j) {
      final Z term = Binomial.binomial(n, j).multiply(Binomial.binomial(target - stride * j + n - 1, n - 1));
      result = (j & 1) == 0 ? result.add(term) : result.subtract(term);
    }
    return result;
  }

  /**
   * Count orbits on labels -k through k with label sum zero.
   * @param n number of beads
   * @param k greatest absolute label
   * @param reversal whether reflections are included
   * @return orbit count
   */
  public static Z zeroSum(final int n, final int k, final boolean reversal) {
    final IntFunction<Z> cycles = d -> wordSum(d, k, 0);
    if (!reversal) {
      return NecklaceOrbits.necklaces(n, cycles);
    }
    Z vertex = Z.ZERO;
    if ((n & 1) == 1) {
      for (int s = -k / 2; s <= k / 2; ++s) {
        vertex = vertex.add(wordSum(n / 2, k, s));
      }
      return NecklaceOrbits.bracelets(n, cycles, vertex, Z.ZERO);
    }
    for (int s = -k; s <= k; ++s) {
      // The two fixed beads have sum -2*s; the other beads have weight two.
      vertex = vertex.add(wordSum(n / 2 - 1, k, s).multiply(2L * k + 1 - 2L * Math.abs(s)));
    }
    return NecklaceOrbits.bracelets(n, cycles, vertex, wordSum(n / 2, k, 0));
  }
}
