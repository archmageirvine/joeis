package irvine.oeis.a326;

import irvine.math.graph.CountMaximalCliques;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326363 Number of maximal intersecting antichains of subsets of {1..n}.
 * @author Gregory Morse
 */
public class A326363 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int size = Z.ONE.shiftLeft(++mN).intValueExact();
    final Graph g = GraphFactory.create(size);
    for (int i = 1; i < size; ++i) {
      for (int j = 1; j < i; ++j) {
        final int common = i & j;
        if (common != 0 && common != j) {
          g.addEdge(i, j);
        }
      }
    }
    return CountMaximalCliques.count(g);
  }
}
