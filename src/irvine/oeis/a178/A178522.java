package irvine.oeis.a178;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A178522 Triangle read by rows: T(n,k) is the number of nodes at level k in the Fibonacci tree of order n (n&gt;=0, 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A178522 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A178522() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 1, -1}, {2, 1, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}, {3, 1, 1}});
  }
}
