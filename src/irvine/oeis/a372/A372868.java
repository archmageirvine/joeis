package irvine.oeis.a372;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A372868 Irregular triangle read by rows: T(n,k) is the number of flattened Catalan words of length n with exactly k runs of weak ascents, with 1 &lt;= k &lt;= ceiling(n/2).
 * @author Gregory Morse
 */
public class A372868 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A372868() {
    super(1, 1, 1, n -> (n + 1) / 2,
      new int[][] {{1, 1, 1}, {2, 1, -2}},
      new int[][] {{0, 0, 1}, {1, 0, -4}, {2, 0, 4}, {2, 1, -1}});
  }
}
