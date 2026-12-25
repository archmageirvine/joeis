package irvine.oeis.a181;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A181368 Triangle read by rows: T(n,k) is the number of L-convex polyominoes of semiperimeter n, having k maximal rectangles (n &gt;= 2, 1 &lt;= k &lt;= floor(n/2)). An L-convex polyomino is a convex polyomino in which any two cells can be connected by a path internal to the polyomino and which has at most 1 change of direction (i.e., one of the four orientations of the letter L). A maximal rectangle in an L-convex polyomino P is a rectangle included in P that is maximal with respect to inclusion.
 * @author Gregory Morse
 */
public class A181368 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A181368() {
    super(2, 2, 1, n -> n / 2,
      new int[][] {{2, 1, 1}, {3, 1, -2}, {4, 1, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -4}, {2, 0, 6}, {2, 1, -4}, {3, 0, -4}, {3, 1, 4}, {4, 0, 1}, {4, 1, -1}});
  }
}
