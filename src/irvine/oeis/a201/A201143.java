package irvine.oeis.a201;

import irvine.oeis.triangle.BipartiteGraphEdgeTriangle;

/**
 * A201143 Irregular triangular array read by rows T(n,k) is the number of 2-colored labeled graphs that have exactly k edges, n &gt;= 2, 0 &lt;= k &lt;= A033638(n).
 * @author Gregory Morse
 */
public class A201143 extends BipartiteGraphEdgeTriangle {
  /** Construct the sequence. */
  public A201143() {
    super(2, 2, Mode.UNNAMED_COLORS);
  }
}
