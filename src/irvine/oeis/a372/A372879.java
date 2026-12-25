package irvine.oeis.a372;

import irvine.oeis.triangle.BivariateRationalRows;

/**
 * A372879 Irregular triangle read by rows: T(n,k) is the number of flattened Catalan words of length n with exactly k short peak, with k &gt;= 0.
 * @author Gregory Morse
 */
public class A372879 extends BivariateRationalRows {

  /** Construct the sequence. */
  public A372879() {
    super(1, 1, 0,
      new int[][] {{1, 0, 1}, {2, 0, -2}},
      new int[][] {{0, 0, 1}, {1, 0, -4}, {2, 0, 4}, {2, 1, -1}, {3, 0, -1}, {3, 1, 1}});
  }
}
