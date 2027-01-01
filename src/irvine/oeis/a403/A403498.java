package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.graph.IndependencePolynomial;
import irvine.math.group.PolynomialRing;
import irvine.math.nauty.GenerateGraphs;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.ParallelGenerateGraphsSequence;
import irvine.oeis.graph.Homology;

/**
 * A403498 Number of nonisomorphic graphs on n vertices whose independence polynomial vanishes at -1 while their independence complex has nonzero reduced rational homology, and for which no proper induced subgraph has both properties.
 * @author Sean A. Irvine
 */
public class A403498 extends ParallelGenerateGraphsSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final ArrayList<Set<Graph>> MINIMAL = new ArrayList<>();

  private static boolean[][] adj(final Graph graph) {
    final boolean[][] adj = new boolean[graph.order()][graph.order()];
    for (int u = 0; u < graph.order(); ++u) {
      for (int v = graph.nextVertex(u, -1); v >= 0; v = graph.nextVertex(u, v)) {
        adj[u][v] = true;
      }
    }
    return adj;
  }

  /**
   * Construct the adjacency matrix of an induced subgraph.
   * @param adj original adjacency matrix
   * @param vertices selected vertices
   * @return induced adjacency matrix
   */
  private static Graph inducedGraph(final boolean[][] adj, final int[] vertices) {
    final int n = vertices.length;
    final Graph result = GraphFactory.create(n);
    for (int i = 0; i < n; ++i) {
      for (int j = i + 1; j < n; ++j) {
        if (adj[vertices[i]][vertices[j]]) {
          result.addEdge(i, j);
          result.addEdge(j, i);
        }
      }
    }
    return result;
  }

  /**
   * Check whether a graph is minimal with respect to both properties.
   * @param adj adjacency matrix
   * @return true if no proper induced subgraph has both properties
   */
  private static boolean isMinimal(final boolean[][] adj) {
    final int n = adj.length;
    // Enumerate all nonempty proper vertex subsets.
    for (int mask = 1; mask < (1 << n) - 1; ++mask) {
      final int size = Integer.bitCount(mask);
      if (size < 5) {
        continue; // can never satisfy conditions
      }
      final int[] vertices = new int[size];
      int p = 0;
      for (int v = 0; v < n; ++v) {
        if ((mask & (1 << v)) != 0) {
          vertices[p++] = v;
        }
      }
      final Graph subGraph = GraphUtils.canon(inducedGraph(adj, vertices));
      if (MINIMAL.get(size - 5).contains(subGraph)) {
        return false;
      }
    }
    return true;
  }

  private static boolean accept(final Graph graph) {
    if (RING.eval(IndependencePolynomial.getPolynomial(graph), Z.NEG_ONE).isZero()) {
      final boolean[][] adj = adj(graph);
      if (Homology.hasNonzeroReducedHomology(adj) && isMinimal(adj)) {
        MINIMAL.get(graph.order() - 5).add(GraphUtils.canon(graph));
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A403498() {
    super(4, 4, 0, () -> g -> accept(g) ? 1 : 0);
  }

  @Override
  protected void graphGenInit(final GenerateGraphs gg) {
    gg.setVertices(mN);
    gg.setMinEdges(mN - 1);
    gg.setMaxEdges(mN * (mN - 1) / 2);
    gg.setConnectionLevel(1);
  }

  @Override
  public Z next() {
    MINIMAL.add(ConcurrentHashMap.newKeySet());
    return super.next();
  }
}
