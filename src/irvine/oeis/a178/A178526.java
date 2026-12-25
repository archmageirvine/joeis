package irvine.oeis.a178;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A178526 Triangle read by rows: T(n,k) is the number of nodes of cost k in the Fibonacci tree of order n.
 * @author Gregory Morse
 */
public class A178526 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A178526() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}, {1, 1, -1}, {2, 1, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}, {2, 1, 1}, {2, 2, -1}, {3, 2, 1}});
  }
}
