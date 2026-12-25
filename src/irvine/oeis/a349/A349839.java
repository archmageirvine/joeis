package irvine.oeis.a349;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A349839 Triangle T(n,k) built by placing all ones on the left edge, [1,0,0,0] repeated on the right edge, and filling the body using the Pascal recurrence T(n,k) = T(n-1,k) + T(n-1,k-1).
 * @author Gregory Morse
 */
public class A349839 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A349839() {
    super(0, 0, 0, n -> n,
      new int[][] {{0, 0, 1}, {1, 1, -1}},
      new int[][] {{0, 0, 1}, {1, 0, -1}, {1, 1, -1}, {4, 4, -1}, {5, 4, 1}, {5, 5, 1}});
  }
}
