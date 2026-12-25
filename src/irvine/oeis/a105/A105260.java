package irvine.oeis.a105;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A105260 Triangle read by rows: T(n,k)=C(2n-2k,k), n&gt;=0, 0&lt;=k&lt;=floor(2n/3).
 * @author Gregory Morse
 */
public class A105260 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A105260() {
    super(0, 0, 0, n -> 2 * n / 3,
      new int[][] {{0, 0, 1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {2, 1, -2}, {3, 2, -1}});
  }
}
