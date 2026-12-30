package irvine.oeis.a064;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.nauty.Nauty;
import irvine.math.nauty.NautySet;
import irvine.math.nauty.OptionBlk;
import irvine.math.nauty.StatsBlk;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A064060 Number of connected, homeomorphically irreducible (also called series-reduced) trees with n &gt;= 2 labeled leaves (numbers in nondecreasing order).
 * @author Gregory Morse
 */
public class A064060 extends Sequence2 {

  private int mN = 1;
  private Set<Graph> mTrees = new HashSet<>();
  private Iterator<Z> mRow = Collections.emptyIterator();

  private static Graph canon(final Graph graph, final StatsBlk stats) {
    final int n = graph.order();
    final OptionBlk options = new OptionBlk();
    options.setCanon(1);
    return new Nauty(graph, new int[n], new int[n], new NautySet(n), new int[n], options, stats, new long[100]).canon();
  }

  private void add(final Graph tree, final List<Z> row) {
    final StatsBlk stats = new StatsBlk();
    if (mTrees.add(canon(tree, stats))) {
      // Only the identity fixes every leaf.
      row.add(Functions.FACTORIAL.z(mN).divide(stats.groupSize()));
    }
  }

  private void step() {
    final List<Z> row = new ArrayList<>();
    if (++mN == 2) {
      final Graph edge = GraphFactory.create(2);
      edge.addEdge(0, 1);
      add(edge, row);
    } else {
      final Set<Graph> prev = mTrees;
      mTrees = new HashSet<>();
      // Reverse deleting a leaf and suppressing any resulting degree-two vertex.
      for (final Graph g : prev) {
        final int n = g.order();
        for (int v = 0; v < n; ++v) {
          if (g.degree(v) > 1) {
            final Graph h = g.copy(n + 1);
            h.addEdge(v, n);
            add(h, row);
          }
          for (int u = 0; u < v; ++u) {
            if (g.isAdjacent(u, v)) {
              final Graph h = g.copy(n + 2);
              h.removeEdge(u, v);
              h.addEdge(u, n);
              h.addEdge(v, n);
              h.addEdge(n, n + 1);
              add(h, row);
            }
          }
        }
      }
    }
    Collections.sort(row);
    mRow = row.iterator();
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      step();
    }
    return mRow.next();
  }
}
