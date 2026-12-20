package irvine.oeis.a366;

import java.util.HashMap;
import java.util.Map;

import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366518 Number of independent vertex sets in the n-middle layer graph.
 * @author Georg Fischer
 */
public class A366518 extends LambdaSequence {

  /** Construct the sequence. */
  public A366518() {
    super(1, n -> {
      // Index the upper layer by complements. Choosing a lower vertex
      // excludes its Kneser neighbors in the upper layer.
      final Graph g = GraphFactory.kneser(2 * n.intValue() + 1, n.intValue());
      Map<Z, Z> counts = new HashMap<>();
      counts.put(Z.ZERO, Z.ONE);
      for (int v = 0; v < g.order(); ++v) {
        Z neighbors = Z.ZERO;
        Z done = Z.ZERO;
        for (int w = g.nextVertex(v, -1); w >= 0; w = g.nextVertex(v, w)) {
          neighbors = neighbors.setBit(w);
          if (g.nextVertex(w, v) < 0) {
            done = done.setBit(w);
          }
        }
        // Every unblocked upper vertex losing its last neighbor is now optional.
        final Map<Z, Z> next = new HashMap<>();
        for (final Map.Entry<Z, Z> e : counts.entrySet()) {
          final Z mask = e.getKey();
          next.merge(mask.andNot(done), e.getValue().shiftLeft(done.andNot(mask).bitCount()), Z::add);
          next.merge(mask.or(neighbors).andNot(done), e.getValue(), Z::add);
        }
        counts = next;
      }
      return counts.get(Z.ZERO);
    });
  }
}
