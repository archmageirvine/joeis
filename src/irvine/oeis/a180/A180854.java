package irvine.oeis.a180;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180854 Square array read by antidiagonals: T(m,n) is the Wiener index of the lollipop graph L(m,n) (m&gt;=1, n&gt;=1). L(m,n) is the graph obtained by joining the complete graph K_m to the path graph P_n by an edge. The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A180854 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180854() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attachPath(m, n, Binomial.binomial(m, 2), m - 1L);
  }
}
