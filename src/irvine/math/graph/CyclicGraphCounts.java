package irvine.math.graph;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts of graphs invariant under cyclic rotations.
 * @author Gregory Morse
 */
public final class CyclicGraphCounts {

  private CyclicGraphCounts() { }

  private static Z fixed(final int cycles, final long order) {
    // Edges between vertex cycles have order orbits per pair. Within
    // a cycle, each unoriented nonzero cyclic distance gives one orbit.
    return Z.ONE.shiftLeft((long) cycles * (cycles - 1) / 2 * order + cycles * (order / 2));
  }

  private static Z covering(final int cycles, final long order) {
    Z sum = Z.ZERO;
    for (int k = 0; k <= cycles; ++k) {
      final Z term = Binomial.binomial(cycles, k).multiply(fixed(k, order));
      sum = ((cycles - k) & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }

  /**
   * Count graphs with trivial rotational stabilizer.
   * @param n number of vertices
   * @param cover require every vertex to be incident with an edge
   * @return count
   */
  public static Z aperiodic(final int n, final boolean cover) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z div : Jaguar.factor(n).divisors()) {
      final int order = div.intValueExact();
      final int mu = Functions.MOBIUS.i(order);
      if (mu != 0) {
        final int cycles = n / order;
        sum = sum.add((cover ? covering(cycles, order) : fixed(cycles, order)).multiply(mu));
      }
    }
    return sum;
  }

  /**
   * Count rotational orbits of covering graphs.
   * @param n number of vertices
   * @return count
   */
  public static Z coveringNecklaces(final int n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z div : Jaguar.factor(n).divisors()) {
      final int order = div.intValueExact();
      sum = sum.add(covering(n / order, order).multiply(Functions.PHI.l(order)));
    }
    return sum.divide(n);
  }

  private static Z[] connectedComponents(final int cycles, final int order) {
    final Z[] fixed = new Z[cycles + 1];
    final Z[] connected = new Z[cycles + 1];
    for (int k = 1; k <= cycles; ++k) {
      fixed[k] = fixed(k, order);
      Z count = fixed[k];
      for (int j = 1; j < k; ++j) {
        count = count.subtract(Binomial.binomial(k - 1, j).multiply(fixed[j]).multiply(connected[k - j]));
      }
      connected[k] = count;
    }
    return connected;
  }

  /**
   * Count rotational orbits of connected covering graphs.
   * @param n number of vertices
   * @return count
   */
  public static Z connectedNecklaces(final int n) {
    if (n <= 1) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int order = d.intValueExact();
      final int cycles = n / order;
      final Z[] connected = connectedComponents(cycles, order);
      for (final Z e : Jaguar.factor(cycles).divisors()) {
        final int mu = Functions.MOBIUS.i(e);
        if (mu != 0) {
          final int k = cycles / e.intValueExact();
          sum = sum.add(connected[k].multiply(mu).multiply(Functions.PHI.z(d.multiply(e))).multiply(e.pow(k - 1)));
        }
      }
    }
    return sum.divide(n);
  }
}
