package irvine.oeis.a117;

import irvine.oeis.triangle.BipartiteGraphEdgeTriangle;

/**
 * A117279 Triangle read by rows: T(n,k) is number of labeled bipartite graphs with n nodes and k edges.
 * @author Gregory Morse
 */
public class A117279 extends BipartiteGraphEdgeTriangle {
  /** Construct the sequence. */
  public A117279() {
    super(0, 0, Mode.ALL);
  }
}
