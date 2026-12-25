package irvine.oeis.a100;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A100898 Triangle read by rows: T(n,k) is the number of k-matchings of the fan graph on n+1 vertices (i.e., the join of the path graph on n vertices with one extra vertex).
 * @author Gregory Morse
 */
public class A100898 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A100898() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, 1}, {2, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 0, 1}, {2, 1, -2}, {3, 1, 2}, {4, 2, 1}});
  }
}
