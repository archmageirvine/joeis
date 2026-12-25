package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192030 Square array read by antidiagonals: W(n,p) (n&gt;=1, p&gt;=1) is the Wiener index of the graph G(n,p) obtained in the following way: consider n copies of a star tree with p-1 edges, add a vertex to their union, and connect this vertex with the roots of the star trees.
 * @author Gregory Morse
 */
public class A192030 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192030() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n, Z.valueOf(n - 1L).square(), n - 1L, Z.valueOf(m).multiply(m - 1L), true);
  }
}
