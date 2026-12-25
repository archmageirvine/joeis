package irvine.oeis.a191;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A191530 Triangle read by rows: T(n,k) is the number of dispersed Dyck paths of semilength n (i.e., Motzkin paths of length n with no (1,0)-steps at positive heights) for which the sum of the lengths of the initial and final horizontal segments is k (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A191530 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A191530() {
    super(0, n -> n, 1,
      new int[][] {{0, 0, -1}, {1, 0, 4}, {1, 1, 2}, {2, 0, -3}, {2, 1, -10}, {2, 2, -1}, {3, 0, -2}, {3, 1, 10}, {3, 2, 8}, {4, 1, 4}, {4, 2, -11}, {4, 3, -2}, {5, 2, -2}, {5, 3, 4}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -2}, {2, 0, 1}, {2, 1, 4}, {2, 2, 1}, {3, 1, -2}, {3, 2, -2}, {4, 2, 1}},
      new int[][] {{0, 0, 2}, {1, 0, -4}, {1, 1, -8}, {2, 1, 16}, {2, 2, 12}, {3, 2, -24}, {3, 3, -8}, {4, 3, 16}, {4, 4, 2}, {5, 4, -4}},
      new int[][] {{0, 0, 1}, {2, 0, -4}});
  }
}
