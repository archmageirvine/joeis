package irvine.oeis.a338;

import irvine.math.MemoryFunctionInt2;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.graph.GraphUtils;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A338029 Square array T(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where T(n,k) is the number of spanning trees in the n X k king graph.
 * @author Gregory Morse
 */
public class A338029 extends AntidiagonalSequence {
  /** Construct the sequence. */
  public A338029() {
    super(1, new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 1 || k == 1) {
          return Z.ONE;
        }
        final Graph graph = GraphFactory.grid(n, k);
        for (int r = 0; r < n - 1; ++r) {
          for (int c = 0; c < k - 1; ++c) {
            final int i = r * k + c;
            graph.addEdge(i, i + k + 1);
            graph.addEdge(i + 1, i + k);
          }
        }
        return GraphUtils.numberOfSpanningTrees(graph);
      }
    });
  }
}
