package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192032 Square array read by antidiagonals: W(m,n) (m &gt;= 0, n &gt;= 0) is the Wiener index of the graph G(m,n) obtained in the following way: connect by an edge the center of an m-edge star with the center of an n-edge star. The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A192032 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192032() {
    super(0, 0, 0, -1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return Z.valueOf(m + (long) n + 1).square().add(Z.valueOf(m).multiply(n));
  }
}
