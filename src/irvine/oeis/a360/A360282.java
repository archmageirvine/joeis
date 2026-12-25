package irvine.oeis.a360;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A360282 Triangle read by rows. T(n, k) = (1/2) * binomial(2*(n - k + 1), n - k + 1) * binomial(2*n - k, k - 1) for n &gt; 0, T(0, 0) = 1.
 * @author Gregory Morse
 */
public class A360282 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A360282() {
    super(0, n -> n, 0,
      new int[][] {{0, 0, 2}, {0, 1, -1}, {1, 0, -8}, {1, 2, 2}, {2, 2, 2}, {2, 3, -1}},
      new int[][] {{0, 1, 1}, {1, 2, -1}},
      new int[][] {{0, 0, 2}, {1, 0, -8}, {1, 1, -4}, {2, 2, 2}},
      new int[][] {{0, 0, 1}, {1, 0, -4}, {1, 1, -2}, {2, 2, 1}});
  }
}
