package irvine.oeis.a381;

import irvine.oeis.triangle.OrderedColoredGraphTriangle;

/**
 * A381058 Irregular triangular array read by rows. Let S_n be the set of labeled graphs G on [n] with 2-colored nodes where black nodes are only connected to white nodes and vice versa.  Orient the edges in each such graph G from black to white.  T(n,k) is the number of graphs in S_n containing exactly k descents, n&gt;=0, 0&lt;=k&lt;=A002620(n).
 * @author Gregory Morse
 */
public class A381058 extends OrderedColoredGraphTriangle {
  /** Construct the sequence. */
  public A381058() {
    super(Mode.TWO);
  }
}
