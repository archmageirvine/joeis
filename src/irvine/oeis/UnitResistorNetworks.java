package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import irvine.math.graph.Graph;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Resistances of two-terminal networks of up to eleven unit resistors.
 * @author Gregory Morse
 */
public abstract class UnitResistorNetworks extends FiniteSequence {

  /** Output for a sorted list of resistances. */
  protected enum Part { NUMERATOR, DENOMINATOR, SCALED }

  private static int[] trees(final Graph graph) {
    final int[] edges = new int[graph.size()];
    int pos = 0;
    for (int u = 0; u < graph.order(); ++u) {
      for (int v = u + 1; v < graph.order(); ++v) {
        if (graph.isAdjacent(u, v)) {
          edges[pos++] = (1 << u) | (1 << v);
        }
      }
    }
    final List<Integer> trees = new ArrayList<>();
    for (int mask = 1; mask < 1 << edges.length; ++mask) {
      if (Integer.bitCount(mask) == graph.order() - 1) {
        int reached = 1;
        int previous;
        do {
          previous = reached;
          for (int m = mask; m != 0; m &= m - 1) {
            final int ends = edges[Integer.numberOfTrailingZeros(m)];
            if ((reached & ends) != 0) {
              reached |= ends;
            }
          }
        } while (previous != reached);
        if (Integer.bitCount(reached) == graph.order()) {
          trees.add(mask);
        }
      }
    }
    return trees.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void evaluate(final Set<Q> values, final int[] trees, final Q[] edges) {
    final long[] included = new long[edges.length];
    long total = 0;
    // Clear the common denominator of all tree conductances. Each weight is
    // bounded by 2^12 since the substituted networks use at most 12 edges.
    for (final int tree : trees) {
      long weight = 1;
      for (int i = 0; i < edges.length; ++i) {
        if (edges[i] != Q.ONE) {
          weight *= ((tree & (1 << i)) == 0 ? edges[i].num() : edges[i].den()).longValueExact();
        }
      }
      total += weight;
      for (int m = tree; m != 0; m &= m - 1) {
        included[Integer.numberOfTrailingZeros(m)] += weight;
      }
    }
    // Regard each unit edge in turn as an extra edge joining the terminals.
    // The trees containing it correspond to separating two-forests after deletion.
    for (int i = 0; i < edges.length; ++i) {
      if (edges[i] == Q.ONE) {
        values.add(new Q(included[i], total - included[i]));
      }
    }
  }

  private static void substitute(final List<Set<Q>> levels, final Set<Q> values, final int[] trees, final Q[] edges, final int pos, final int extra) {
    if (pos == edges.length) {
      evaluate(values, trees, edges);
      return;
    }
    for (int k = pos + 1 == edges.length ? extra : 0; k <= extra; ++k) {
      for (final Q r : levels.get(k + 1)) {
        edges[pos] = r;
        substitute(levels, values, trees, edges, pos + 1, extra - k);
      }
    }
  }

  private static Set<Q> nextLevel(final List<Set<Q>> levels, final int n) {
    final Set<Q> values = new HashSet<>();
    for (int k = 1; k <= n / 2; ++k) {
      for (final Q a : levels.get(k)) {
        for (final Q b : levels.get(n - k)) {
          final Q sum = a.add(b);
          values.add(sum);
          values.add(a.multiply(b).divide(sum));
        }
      }
    }
    // A minimal network has no dangling part. Add a terminal edge and
    // collapse series and parallel pairs. A series or parallel split at
    // the terminals was handled above. Otherwise the core is simple,
    // biconnected and has minimum degree three, so 3v <= 2(n+1).
    for (int v = 4; 3 * v <= 2 * (n + 1); ++v) {
      final GenerateGraphs gen = new GenerateGraphs(1);
      gen.setVertices(v);
      gen.setMinDeg(3);
      gen.setMaxEdges(n + 1);
      gen.setConnectionLevel(2);
      gen.setProcessor(g -> substitute(levels, values, trees(g), new Q[g.size()], 0, n + 1 - g.size()));
      gen.sanitizeParams();
      gen.run(0, 0, 0);
    }
    return values;
  }

  private static List<Z> terms(final int n, final boolean asymmetric, final Part part) {
    if (n < 2 || n > 11) {
      throw new IllegalArgumentException();
    }
    final List<Set<Q>> levels = new ArrayList<>();
    levels.add(Collections.emptySet());
    levels.add(Collections.singleton(Q.ONE));
    final Set<Q> seen = new HashSet<>(levels.get(1));
    for (int k = 2; k <= n; ++k) {
      final Set<Q> values = nextLevel(levels, k);
      values.removeAll(seen);
      levels.add(values);
      seen.addAll(values);
    }
    final TreeSet<Q> sorted = new TreeSet<>(asymmetric ? seen : levels.get(n));
    sorted.removeIf(r -> asymmetric ? seen.contains(r.reciprocal()) : r.compareTo(Q.ONE) >= 0);
    if (part == Part.SCALED) {
      // The common denominator includes resistances above one as well.
      final Z scale = levels.get(n).stream().map(Q::den).reduce(Z.ONE, Z::lcm);
      return sorted.stream().map(r -> scale.divide(r.den()).multiply(r.num())).collect(Collectors.toList());
    }
    return sorted.stream().map(r -> part == Part.NUMERATOR ? r.num() : r.den()).collect(Collectors.toList());
  }

  /**
   * Construct the sequence.
   * @param n number of resistors
   * @param asymmetric select values realizable with at most n resistors but not their reciprocals;
   * otherwise select values below one requiring exactly n resistors
   * @param part output type
   */
  protected UnitResistorNetworks(final int n, final boolean asymmetric, final Part part) {
    super(1, FINITE, terms(n, asymmetric, part));
  }
}
