package irvine.oeis.a220;

import irvine.oeis.triangle.BivariateSquareRootRows;

/**
 * A220178 Triangle where the g.f. for row n equals  d^n/dx^n (1+x+x^2)^n / n!  for n&gt;=0, as read by rows.
 * @author Gregory Morse
 */
public class A220178 extends BivariateSquareRootRows {

  /** Construct the sequence. */
  public A220178() {
    super(0, n -> n, 0,
      new int[][] {},
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -4}, {2, 0, -3}},
      new int[][] {{0, 0, 1}, {1, 0, -2}, {1, 1, -4}, {2, 0, -3}});
  }
}
