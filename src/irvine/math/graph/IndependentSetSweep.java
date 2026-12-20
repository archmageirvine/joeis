package irvine.math.graph;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count independent vertex or edge sets by sweeping vertices in label order.
 * @author Gregory Morse
 */
public final class IndependentSetSweep {

  private IndependentSetSweep() { }

  /**
   * Count sets, including the empty set, in a simple undirected graph.
   * @param g graph, preferably labeled to keep the frontier small
   * @param edges count matchings instead of independent vertex sets
   * @return number of sets
   */
  public static Z count(final Graph g, final boolean edges) {
    // The mask contains future vertices already matched or forbidden.
    Map<Z, Z> counts = new HashMap<>();
    counts.put(Z.ZERO, Z.ONE);
    for (int v = 0; v < g.order(); ++v) {
      Z neighbors = Z.ZERO;
      for (int w = g.nextVertex(v, v); w >= 0; w = g.nextVertex(v, w)) {
        neighbors = neighbors.setBit(w);
      }
      final Map<Z, Z> next = new HashMap<>();
      for (final Map.Entry<Z, Z> e : counts.entrySet()) {
        final Z mask = e.getKey();
        final Z ways = e.getValue();
        if (mask.testBit(v)) {
          next.merge(mask.clearBit(v), ways, Z::add);
        } else {
          next.merge(mask, ways, Z::add);
          if (edges) {
            for (int w = g.nextVertex(v, v); w >= 0; w = g.nextVertex(v, w)) {
              if (!mask.testBit(w)) {
                next.merge(mask.setBit(w), ways, Z::add);
              }
            }
          } else {
            next.merge(mask.or(neighbors), ways, Z::add);
          }
        }
      }
      counts = next;
    }
    return counts.get(Z.ZERO);
  }
}
