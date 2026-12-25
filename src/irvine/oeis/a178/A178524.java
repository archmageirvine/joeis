package irvine.oeis.a178;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A178524 Triangle read by rows: T(n,k) is the number of leaves at level k in the Fibonacci tree of order n (n&gt;=0, 0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A178524 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A178524() {
    super(0, 0, 0,
      new int[][] {{0, 0, 1}, {1, 0, 1}, {1, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 1, -1}, {2, 1, -1}});
  }
}
