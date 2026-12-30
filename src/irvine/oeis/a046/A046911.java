package irvine.oeis.a046;

import java.util.Collections;
import java.util.Set;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.Quasiorders;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A046911 Number of isomorphism classes of irreducible quasiorders with n labeled points.
 * @author Gregory Morse
 */
public class A046911 extends Sequence0 {

  private Set<Graph> mOrders;

  /**
   * Test whether the order is irreducible under ordinal sum.
   * @param g quasiorder without its reflexive loops
   * @return true if no nontrivial ordinal sum decomposition exists
   */
  protected boolean accept(final Graph g) {
    final Graph ties = GraphFactory.create(g.order());
    for (int v = 1; v < g.order(); ++v) {
      for (int u = 0; u < v; ++u) {
        if (g.isAdjacent(u, v) == g.isAdjacent(v, u)) {
          ties.addEdge(u, v);
        }
      }
    }
    return ties.isConnected();
  }

  @Override
  public Z next() {
    if (mOrders == null) {
      mOrders = Collections.singleton(GraphFactory.createDigraph(0));
      return Z.ONE;
    }
    mOrders = Quasiorders.extend(mOrders, false);
    return Z.valueOf(mOrders.stream().filter(this::accept).count());
  }
}
