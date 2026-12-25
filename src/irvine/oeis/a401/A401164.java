package irvine.oeis.a401;

import irvine.oeis.triangle.OrderedColoredGraphTriangle;

/**
 * A401164 Irregular triangular array read by rows. Let S_n be the set of labeled graphs G on [n] with 2-colored nodes where black nodes are only connected to white nodes and vice versa. Orient the edges in each such graph G from black to white. T(n,k) is the number of graphs in S_n containing no descents and k edges, n&gt;=0, 0&lt;=k&lt;=A002620(n).
 * @author Gregory Morse
 */
public class A401164 extends OrderedColoredGraphTriangle {
  /** Construct the sequence. */
  public A401164() {
    super(Mode.ASCENTS);
  }
}
