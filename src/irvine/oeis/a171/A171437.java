package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A171437 Square array read by antidiagonals: T(m,n) is the Wiener index of the prism graph C(m) x P(n) (m&gt;=3, n&gt;=1). The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A171437 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A171437() {
    super(3, 3, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.product(m, n, GraphDistanceSums.cycle(m), GraphDistanceSums.path(n));
  }
}
