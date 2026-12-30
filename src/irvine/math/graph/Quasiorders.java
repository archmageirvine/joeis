package irvine.math.graph;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.nauty.Nauty;
import irvine.math.nauty.NautySet;
import irvine.math.nauty.OptionBlk;
import irvine.math.nauty.StatsBlk;
import irvine.math.z.Z;

/**
 * Unlabeled finite quasiorders, represented without reflexive loops.
 * @author Gregory Morse
 */
public final class Quasiorders {

  private Quasiorders() { }

  private static Graph canon(final Graph graph, final StatsBlk stats) {
    final int n = graph.order();
    final OptionBlk options = new OptionBlk();
    options.setCanon(1);
    options.setDigraph(true);
    return new Nauty(graph, new int[n], new int[n], new NautySet(n), new int[n], options, stats, new long[100]).canon();
  }

  // Remove a point from a maximal equivalence class. In reverse it either
  // duplicates a maximal point, or sits above an order ideal.
  private static void extend(final Set<Graph> next, final Graph g) {
    final int n = g.order();
    for (int v = 0; v < n; ++v) {
      final Graph h = g.copy(n + 1);
      for (int u = 0; u < n; ++u) {
        if (u == v || g.isAdjacent(u, v)) {
          h.addEdge(u, n);
        }
        if (u == v || g.isAdjacent(v, u)) {
          h.addEdge(n, u);
        }
      }
      next.add(canon(h, new StatsBlk()));
    }
    ideals(next, g.copy(n + 1), 0);
  }

  private static void ideals(final Set<Graph> next, final Graph g, final int v) {
    final int n = g.order() - 1;
    if (v == n) {
      next.add(canon(g, new StatsBlk()));
      return;
    }
    boolean include = true;
    boolean exclude = true;
    for (int u = 0; u < v; ++u) {
      if (g.isAdjacent(u, n)) {
        exclude &= !g.isAdjacent(v, u);
      } else {
        include &= !g.isAdjacent(u, v);
      }
    }
    if (exclude) {
      ideals(next, g, v + 1);
    }
    if (include) {
      g.addEdge(v, n);
      ideals(next, g, v + 1);
      g.removeEdge(v, n);
    }
  }

  /**
   * Extend a complete set of representatives by one point.
   * @param orders representatives of the previous size
   * @param posets restrict to antisymmetric orders
   * @return all representatives of the next size
   */
  public static Set<Graph> extend(final Set<Graph> orders, final boolean posets) {
    final Set<Graph> next = new HashSet<>();
    for (final Graph g : orders) {
      if (posets) {
        ideals(next, g.copy(g.order() + 1), 0);
      } else {
        extend(next, g);
      }
    }
    return next;
  }

  /**
   * Count labelings by orbit-stabilizer.
   * @param g quasiorder
   * @return number of distinct labeled orders
   */
  public static Z labelings(final Graph g) {
    final StatsBlk stats = new StatsBlk();
    canon(g, stats);
    return Functions.FACTORIAL.z(g.order()).divide(stats.groupSize());
  }

  /**
   * Test connectedness of the comparability graph.
   * @param g quasiorder
   * @return true for a connected space
   */
  public static boolean isConnected(final Graph g) {
    final Graph underlying = GraphFactory.create(g.order());
    for (int v = 1; v < g.order(); ++v) {
      for (int u = 0; u < v; ++u) {
        if (g.isAdjacent(u, v) || g.isAdjacent(v, u)) {
          underlying.addEdge(u, v);
        }
      }
    }
    return underlying.isConnected();
  }

  /**
   * Form the product order.
   * @param a first factor
   * @param b second factor
   * @return canonical representative of the product
   */
  public static Graph product(final Graph a, final Graph b) {
    final int m = b.order();
    final Graph h = GraphFactory.createDigraph(a.order() * m);
    for (int u = 0; u < h.order(); ++u) {
      for (int v = 0; v < h.order(); ++v) {
        if (u != v && (u / m == v / m || a.isAdjacent(u / m, v / m))
          && (u % m == v % m || b.isAdjacent(u % m, v % m))) {
          h.addEdge(u, v);
        }
      }
    }
    return canon(h, new StatsBlk());
  }
}
