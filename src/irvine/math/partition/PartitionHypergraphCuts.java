package irvine.math.partition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.VertexConnectivity;
import irvine.math.z.Z;

/**
 * Connectivity of the hypergraph obtained by factoring the parts of a partition.
 * @author Gregory Morse
 */
public final class PartitionHypergraphCuts {

  private PartitionHypergraphCuts() { }

  private static int cut(final Graph graph) {
    final int n = graph.order();
    for (int j = 0; j < n; ++j) {
      if (graph.degree(j) != n - 1) {
        return VertexConnectivity.connectivity(graph);
      }
    }
    // The OEIS convention counts removal of the final surviving node.
    return n;
  }

  /**
   * Compute connectivity in the hypergraph of prime divisor sets.
   * @param parts integer partition
   * @param vertices remove vertices, rather than entire parts
   * @return size of a minimum cut, or zero when already disconnected
   */
  public static int connectivity(final Z[] parts, final boolean vertices) {
    final List<Set<Z>> edges = new ArrayList<>();
    final Map<Z, Integer> labels = new HashMap<>();
    final Graph intersection = GraphFactory.create(parts.length);
    for (int j = 0; j < parts.length; ++j) {
      final Set<Z> e = new HashSet<>();
      for (final Z p : Jaguar.factor(parts[j]).toZArray()) {
        e.add(p);
        labels.computeIfAbsent(p, v -> labels.size());
      }
      for (int k = 0; k < j; ++k) {
        if (edges.get(k).stream().anyMatch(e::contains)) {
          intersection.addEdge(j, k);
        }
      }
      edges.add(e);
    }
    if (!vertices) {
      return cut(intersection);
    }
    if (parts.length == 0 || !intersection.isConnected()) {
      return 0;
    }
    final Graph support = GraphFactory.create(labels.size());
    for (final Set<Z> e : edges) {
      for (final Z p : e) {
        for (final Z q : e) {
          if (p.compareTo(q) < 0 && !support.isAdjacent(labels.get(p), labels.get(q))) {
            support.addEdge(labels.get(p), labels.get(q));
          }
        }
      }
    }
    return cut(support);
  }

  /**
   * Count integer partitions of a given weight by connectivity.
   * @param n partition weight
   * @param vertices use vertex, rather than edge, connectivity
   * @param strict require distinct parts
   * @return counts indexed by connectivity
   */
  public static Z[] distribution(final int n, final boolean vertices, final boolean strict) {
    final long[] counts = new long[n + 1];
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      if (strict) {
        boolean repeated = false;
        for (int j = 1; j < p.length; ++j) {
          repeated |= p[j] == p[j - 1];
        }
        if (repeated) {
          continue;
        }
      }
      final Z[] parts = new Z[p.length];
      for (int j = 0; j < p.length; ++j) {
        parts[j] = Z.valueOf(p[j]);
      }
      ++counts[connectivity(parts, vertices)];
    }
    return java.util.Arrays.stream(counts).mapToObj(Z::valueOf).toArray(Z[]::new);
  }
}
