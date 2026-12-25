package irvine.oeis.a120;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A120933 Triangle read by rows: T(n,k) is the number of binary words of length n for which the length of the maximal leading nondecreasing subword is k (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A120933 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A120933() {
    super(1, 1, 1, n -> n,
      new int[][] {{1, 1, 2}, {2, 1, -3}, {2, 2, -1}, {3, 2, 2}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -2}, {2, 1, 4}, {2, 2, 1}, {3, 2, -2}});
  }
}
