package irvine.math.graph;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count edge subsets whose removal disconnects a graph.
 * @author Gregory Morse
 */
public final class CountEdgeCuts {

  private final Z[] mNeighbors;
  private final Map<Z, Z> mConnected = new HashMap<>();

  private CountEdgeCuts(final Graph g) {
    mNeighbors = new Z[g.order()];
    for (int v = 0; v < g.order(); ++v) {
      Z mask = Z.ZERO;
      for (int w = g.nextVertex(v, v); w >= 0; w = g.nextVertex(v, w)) {
        mask = mask.setBit(w);
      }
      mNeighbors[v] = mask;
    }
  }

  private int edges(final Z vertices) {
    int count = 0;
    for (Z s = vertices; !s.isZero(); s = s.and(s.subtract(1))) {
      count += mNeighbors[s.getLowestSetBit()].and(s).bitCount();
    }
    return count;
  }

  private Z connected(final Z vertices) {
    final Z cached = mConnected.get(vertices);
    if (cached != null) {
      return cached;
    }
    // Subtract disconnected spanning subgraphs, classified by the nonempty
    // set outside the component containing the least vertex.
    Z sum = Z.ONE.shiftLeft(edges(vertices));
    final Z rest = vertices.and(vertices.subtract(1));
    for (Z s = rest; !s.isZero(); s = s.subtract(1).and(rest)) {
      sum = sum.subtract(connected(vertices.xor(s)).shiftLeft(edges(s)));
    }
    mConnected.put(vertices, sum);
    return sum;
  }

  /**
   * Count all cuts, not just minimal cuts, in a simple undirected graph.
   * @param g graph
   * @return count of edge cuts
   */
  public static Z count(final Graph g) {
    return Z.ONE.shiftLeft(g.size()).subtract(new CountEdgeCuts(g).connected(Z.ONE.shiftLeft(g.order()).subtract(1)));
  }
}
