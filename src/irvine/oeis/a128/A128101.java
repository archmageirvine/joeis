package irvine.oeis.a128;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A128101 Triangle read by rows: T(n,k) is the number of ways to tile a 4 X n rectangle with k pieces of 2 X 2 tiles and 4(n-k) pieces of 1 X 1 tiles (0&lt;=k&lt;=2*floor(n/2)).
 * @author Gregory Morse
 */
public class A128101 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A128101() {
    super(0, 0, 0, n -> 2 * (n / 2),
      new int[][] {{0, 0, 1}, {1, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}, {2, 1, -2}, {2, 2, -1}, {3, 2, 1}, {3, 3, 1}});
  }
}
