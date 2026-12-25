package irvine.oeis.a245;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A245966 Triangle read by rows: T(n,k) is the number of tilings of a 2 X n board with 1 X 1 and L-shaped tiles (where the L-shaped tiles cover 3 squares) that have k L-shaped tiles.
 * @author Gregory Morse
 */
public class A245966 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A245966() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {2, 1, -4}, {3, 2, -2}});
  }
}
