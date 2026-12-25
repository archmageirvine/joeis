package irvine.oeis.a340;

import irvine.math.MemoryFunctionInt2;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A340425 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) is the number of spanning trees of odd Aztec rectangle of order (n, k).
 * @author Gregory Morse
 */
public class A340425 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A340425() {
    super(1, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        final int corners = (n + 1) * (k + 1);
        final Graph graph = GraphFactory.create(corners + n * k);
        for (int r = 0; r < n; ++r) {
          for (int c = 0; c < k; ++c) {
            final int center = corners + r * k + c;
            final int top = r * (k + 1) + c;
            graph.addEdge(center, top);
            graph.addEdge(center, top + 1);
            graph.addEdge(center, top + k + 1);
            graph.addEdge(center, top + k + 2);
          }
        }
        return GraphUtils.numberOfSpanningTrees(graph);
      }
    });
  }
}
