package irvine.oeis.a121;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A121466 Triangle read by rows: T(n,k) = is the number of directed column-convex polyominoes of area n having along the lower contour exactly k reentrant corners, i.e., a vertical step that is followed by a horizontal step (n &gt;= 1, k &gt;= 0).
 * @author Gregory Morse
 */
public class A121466 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A121466() {
    super(1, 1, 0,
      new int[][] {{1, 0, 1}, {2, 0, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -3}, {2, 0, 2}, {2, 1, -1}});
  }
}
