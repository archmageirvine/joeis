package irvine.oeis.a377;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.cr.CR;
import irvine.math.graph.CountEdgeCuts;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.oeis.LambdaSequence;

/**
 * A377755 Number of edge cuts in the n-polygon diagonal intersection graph.
 * @author Georg Fischer
 */
public class A377755 extends LambdaSequence {

  static Graph polygon(final int n) {
    final CR[] length = new CR[n];
    for (int k = 1; k < n; ++k) {
      length[k] = CR.PI.multiply(k).divide(n).sin().multiply(2);
    }
    // Sort intersections along each chord by the ratio of the two segments.
    // After cross multiplication a difference is an algebraic integer in
    // the 2n-th cyclotomic field (four chord lengths per product). Each
    // conjugate is bounded by 32, so a nonzero norm separates unequal
    // ratios by at least 32^(-(2n-1))/16.
    final List<Map<CR, Integer>> lines = new ArrayList<>();
    for (int k = 0; k < n * n; ++k) {
      lines.add(new TreeMap<>((x, y) -> x.compareTo(y, -10 * n)));
    }
    int order = n;
    for (int a = 0; a < n; ++a) {
      for (int b = a + 1; b < n; ++b) {
        final Map<CR, Integer> ab = lines.get(a * n + b);
        for (int c = a + 1; c < b; ++c) {
          for (int d = b + 1; d < n; ++d) {
            // By similar triangles, AP/PB = AC * AD / (BC * BD).
            final CR t = length[c - a].multiply(length[d - a]).divide(length[b - c].multiply(length[d - b]));
            // The first chord through a multiple crossing meets all others
            // there before any pair of those chords is processed.
            if (!ab.containsKey(t)) {
              ab.put(t, order++);
            }
            final CR u = length[c - a].multiply(length[b - c]).divide(length[d - a].multiply(length[d - b]));
            lines.get(c * n + d).put(u, ab.get(t));
          }
        }
      }
    }
    final Graph g = GraphFactory.create(order);
    for (int a = 0; a < n; ++a) {
      for (int b = a + 1; b < n; ++b) {
        int prev = a;
        for (final int v : lines.get(a * n + b).values()) {
          g.addEdge(prev, v);
          prev = v;
        }
        g.addEdge(prev, b);
      }
    }
    return g;
  }

  /** Construct the sequence. */
  public A377755() {
    super(3, n -> CountEdgeCuts.count(polygon(n.intValue())));
  }
}
