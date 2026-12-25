package irvine.oeis.a275;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A275435 Triangle read by rows: T(n,k) is the number of 00-avoiding binary words of length n having degree of asymmetry equal to k (n&gt;=0; 0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A275435 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A275435() {
    super(0, 0, 0, n -> n / 2,
      new int[][] {{0, 0, 1}, {1, 0, 2}, {2, 1, 1}, {3, 0, 1}, {5, 1, -1}},
      new int[][] {{0, 0, 1}, {2, 0, -1}, {2, 1, -1}, {4, 0, -1}, {4, 1, -1}, {6, 1, 1}});
  }
}
