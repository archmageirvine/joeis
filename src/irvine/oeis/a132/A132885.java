package irvine.oeis.a132;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A132885 Triangle read by rows: T(n,k) is the number of paths in the right half-plane from (0,0) to (n,0), consisting of steps U=(1,1), D=(1,-1), h=(1,0) and H=(2,0), having k H=(2,0) steps (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A132885 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A132885() {
    super(0, n -> n / 2, 0,
      new int[][] {},
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 0, -3}, {2, 1, -2}, {3, 1, 2}, {4, 2, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 0, -3}, {2, 1, -2}, {3, 1, 2}, {4, 2, 1}});
  }
}
