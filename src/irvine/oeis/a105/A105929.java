package irvine.oeis.a105;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A105929 Triangle read by rows: T(n,k) is the number of directed column-convex polyominoes of area n, having k columns of height 1 starting at level 0.
 * @author Gregory Morse
 */
public class A105929 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A105929() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}, {1, 0, -4}, {2, 0, 4}},
      new int[][] {{0, 0, 1}, {1, 0, -4}, {1, 1, -1}, {2, 0, 3}, {2, 1, 4}, {3, 0, 2}, {3, 1, -4}, {4, 0, -1}, {4, 1, 1}});
  }
}
