package irvine.oeis.a245;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A245965 Triangle read by rows: T(n,k) is the number of tilings of a 2 X n board with 1 X 1 and L-shaped tiles (where the L-shaped tiles cover 3 squares) that have k 1 X 1 tiles.
 * @author Gregory Morse
 */
public class A245965 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A245965() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 2, -1}, {2, 1, -4}, {3, 0, -2}});
  }
}
