package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180865 Square array read by antidiagonals: T(m,n) is the Wiener index of the stacked book graph B(m,n) (m&gt;=1, n&gt;=1). B(m,n) is defined as the graph Cartesian product S(m+1) x P(n), where S(m+1) is the star graph on m+1 nodes and P(n) is the path graph on n nodes. The Wiener index of a connected graph is the sum of distances between all unordered pairs of nodes in the graph.
 * @author Gregory Morse
 */
public class A180865 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180865() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.product(m + 1, n, Z.valueOf(m).square(), GraphDistanceSums.path(n));
  }
}
