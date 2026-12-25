package irvine.oeis.a218;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A218796 Triangular array read by rows: T(n,k) is the number of compositions of n that have exactly k 3's; n&gt;=0, 0&lt;=k&lt;=floor(n/3).
 * @author Gregory Morse
 */
public class A218796 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A218796() {
    super(0, 0, 0, n -> n / 3,
      new int[][] {{0, 0, 1}, {1, 0, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {3, 0, 1}, {3, 1, -1}, {4, 0, -1}, {4, 1, 1}});
  }
}
