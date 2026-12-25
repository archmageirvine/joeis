package irvine.oeis.a119;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A119440 Triangle read by rows: T(n,k) is the number of binary sequences of length n that start with exactly k 01's (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A119440 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A119440() {
    super(0, 0, 0, n -> n / 2,
      new int[][] {{0, 0, 1}, {2, 0, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 1, -1}, {3, 1, 2}});
  }
}
