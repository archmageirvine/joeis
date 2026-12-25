package irvine.oeis.a354;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A354787 Irregular triangle read by rows: T(n,k) is the number of reduced anti-palindromic compositions of n of length k, n &gt;= 0, 0 &lt;= k &lt;= floor((2*n+1)/3).
 * @author Gregory Morse
 */
public class A354787 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A354787() {
    super(0, 0, 0, n -> (2 * n + 1) / 3,
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, 1}, {2, 1, -1}, {3, 0, 2}, {3, 1, -1}, {4, 0, -1}, {4, 1, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {3, 0, 2}, {3, 2, -1}, {4, 0, -1}, {4, 2, 1}});
  }
}
