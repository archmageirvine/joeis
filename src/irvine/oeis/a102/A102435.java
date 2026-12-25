package irvine.oeis.a102;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A102435 Triangle read by rows: T(n,k) is the number of k-matchings of the corona L'(n) of the ladder graph L(n)=P_2 X P_n. and the complete graph K(1); in other words, L'(n) is the graph constructed from L(n) by adding for each vertex v a new vertex v' and the edge vv'.
 * @author Gregory Morse
 */
public class A102435 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A102435() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -4}, {1, 2, -1}, {2, 1, -1}, {2, 2, -2}, {2, 3, -1}, {3, 3, 1}});
  }
}
