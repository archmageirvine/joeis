package irvine.oeis.a241;

import irvine.oeis.triangle.BipartiteGraphEdgeTriangle;

/**
 * A241669 Irregular triangular array read by rows: T(n,k) is the number of 2-colored simple labeled graphs on n nodes that have exactly k edges, 0&lt;=k&lt;=A002620(n), n&gt;=1.
 * @author Gregory Morse
 */
public class A241669 extends BipartiteGraphEdgeTriangle {
  /** Construct the sequence. */
  public A241669() {
    super(1, 1, Mode.BOTH_COLORS);
  }
}
