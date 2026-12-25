package irvine.oeis.a228;

import irvine.oeis.triangle.BipartiteGraphEdgeTriangle;

/**
 * A228890 Triangular array read by rows.  T(n,k) is the number of 2-colored labeled graphs on n nodes with exactly k edges; n &gt;= 0, 0 &lt;= k &lt;= A002620(n).
 * @author Gregory Morse
 */
public class A228890 extends BipartiteGraphEdgeTriangle {
  /** Construct the sequence. */
  public A228890() {
    super(0, 0, Mode.COLORED);
  }
}
