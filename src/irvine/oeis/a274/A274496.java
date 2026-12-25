package irvine.oeis.a274;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A274496 Triangle read by rows: T(n,k) is the number of binary words of length n having degree of asymmetry equal to k (n &gt;= 0; 0 &lt;= k &lt;= n/2).
 * @author Gregory Morse
 */
public class A274496 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A274496() {
    super(0, 0, 0, n -> n / 2,
      new int[][] {{0, 0, 1}, {1, 0, 2}},
      new int[][] {{0, 0, 1}, {2, 0, -2}, {2, 1, -2}});
  }
}
