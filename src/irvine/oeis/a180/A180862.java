package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180862 Square array read by antidiagonals: T(m,n) is the Wiener index of the flower graph F(m,n) (m&gt;=2, n&gt;=1). F(m,n) is the graph obtained by joining with an edge a node in the star graph on m nodes to an end-node of the path graph P_n. The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A180862 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180862() {
    super(2, 2, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attachPath(m, n, Z.valueOf(m - 1L).square(), 2L * m - 3);
  }
}
