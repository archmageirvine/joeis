package irvine.oeis.a141;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A141905 Triangle read by rows, T(n, k) = binomial(n, k)*A052509(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A141905 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A141905() {
    super(0, n -> n, 1,
      new int[][] {{1, 0, 1}, {2, 0, -2}, {3, 0, 1}, {3, 1, -4}},
      new int[][] {{1, 0, 1}, {2, 0, -3}},
      new int[][] {{0, 0, 2}, {1, 0, -8}, {1, 1, -2}, {2, 0, 10}, {2, 1, -4}, {3, 0, -4}, {3, 1, 14}, {3, 2, 8}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 0, 1}, {2, 1, -4}});
  }
}
