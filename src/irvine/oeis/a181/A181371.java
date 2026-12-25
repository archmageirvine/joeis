package irvine.oeis.a181;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A181371 Triangle read by rows: T(n,k) is the number of ternary words (i.e., finite sequences of 0's, 1's and 2's) of length n having k occurrences of 01's (0 &lt;= k &lt;= floor(n/2)).
 * @author Gregory Morse
 */
public class A181371 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A181371() {
    super(0, 0, 0, n -> n / 2,
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -3}, {2, 0, 1}, {2, 1, -1}});
  }
}
