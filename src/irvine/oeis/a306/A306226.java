package irvine.oeis.a306;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A306226 Triangle read by rows: T(n,k) = Sum_{i=0..n/2} C(n-i,i)*C(n-i,k-i)*C(n-1,i)  (0 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A306226 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A306226() {
    super(0, n -> n, 0,
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -2}, {2, 0, 1}, {2, 1, -2}, {2, 2, -3}},
      new int[][] {{0, 0, 1}, {1, 0, 1}, {1, 1, 1}},
      new int[][] {{0, 0, 2}, {1, 0, -4}, {1, 1, -4}, {2, 0, 2}, {2, 1, -4}, {2, 2, -6}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -2}, {2, 0, 1}, {2, 1, -2}, {2, 2, -3}});
  }
}
