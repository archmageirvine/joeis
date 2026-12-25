package irvine.oeis.a228;

import irvine.oeis.triangle.BipartiteGraphEdgeTriangle;

/**
 * A228861 Irregular triangular array read by rows.  T(n,k) is the number of connected labeled bipartite graphs on n nodes with exactly k edges; n &gt;= 1, 0 &lt;= k &lt;= A002620(n+1).
 * @author Gregory Morse
 */
public class A228861 extends BipartiteGraphEdgeTriangle {
  /** Construct the sequence. */
  public A228861() {
    super(1, 1, Mode.CONNECTED);
  }
}
