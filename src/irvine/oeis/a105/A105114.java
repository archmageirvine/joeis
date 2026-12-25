package irvine.oeis.a105;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A105114 Triangle read by rows: T(n,k) is the number of compositions of n having exactly k parts equal to 2.
 * @author Gregory Morse
 */
public class A105114 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A105114() {
    super(0, 0, 0, n -> n / 2,
      new int[][] {{0, 0, 1}, {1, 0, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 0, 1}, {2, 1, -1}, {3, 0, -1}, {3, 1, 1}});
  }
}
