package irvine.oeis.a335;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A335964 Triangle read by rows, T(n,k) = T(n-1,k) + T(n-3,k-1) + T(n-4,k-2) + delta(n,0)*delta(k,0), T(n,k&lt;0) = T(n&lt;k,k) = 0.
 * @author Gregory Morse
 */
public class A335964 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A335964() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {3, 1, -1}, {4, 2, -1}});
  }
}
