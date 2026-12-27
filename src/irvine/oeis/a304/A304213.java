package irvine.oeis.a304;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A304213 Triangle read by rows: T(0,0) = 1; T(n,k) = 2*T(n-1,k) - 2*T(n-2,k-1) + T(n-3,k-2) for k = 0..floor(2*n/3); T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A304213 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A304213() {
    super(0, 0, 0, n -> 2 * n / 3, new int[][] {{0, 0, 1}}, new int[][] {{0, 0, 1}, {1, 0, -2}, {2, 1, 2}, {3, 2, -1}});
  }
}
