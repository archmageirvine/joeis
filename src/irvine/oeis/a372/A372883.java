package irvine.oeis.a372;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A372883 Irregular triangle read by rows: T(n,k) is the number of flattened Catalan words of length n with exactly k symmetric peaks, with k &gt;= 0.
 * @author Gregory Morse
 */
public class A372883 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A372883() {
    super(1, 1, 0,
      new int[][] {{1, 0, 1}, {2, 0, -3}, {3, 0, 2}},
      new int[][] {{0, 0, 1}, {1, 0, -5}, {2, 0, 8}, {2, 1, -1}, {3, 0, -5}, {3, 1, 2}});
  }
}
