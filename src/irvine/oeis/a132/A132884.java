package irvine.oeis.a132;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A132884 Triangle read by rows: T(n,k) is the number of paths in the right half-plane from (0,0) to (n,0), consisting of steps U=(1,1), D=(1,-1), h=(1,0) and H=(2,0), having k h=(1,0) steps (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A132884 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A132884() {
    super(0, n -> n, 0,
      new int[][] {},
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 1, -2}, {2, 0, -6}, {2, 2, 1}, {3, 1, 2}, {4, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 1, -2}, {2, 0, -6}, {2, 2, 1}, {3, 1, 2}, {4, 0, 1}});
  }
}
