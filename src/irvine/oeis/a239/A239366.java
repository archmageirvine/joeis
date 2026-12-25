package irvine.oeis.a239;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A239366 Triangular array read by rows: T(n,k) is the number of palindromic compositions of n having exactly k 1's, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A239366 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A239366() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}, {1, 1, 1}, {3, 0, 1}, {3, 1, -1}},
      new int[][] {{0, 0, 1}, {2, 0, -1}, {2, 2, -1}, {4, 0, -1}, {4, 2, 1}});
  }
}
