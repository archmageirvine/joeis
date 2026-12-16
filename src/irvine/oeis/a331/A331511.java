package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331511 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by descending antidiagonals, where column k is the expansion of (1 - (k-3)*x)/(1 - 2*(k-1)*x + ((k-3)*x)^2)^(3/2).
 * @author Gregory Morse
 */
public class A331511 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331511() {
    super(0, k -> RING.multiply(quadratic(3L - k, 0), RING.pow(inverseRoot(-2L * (k - 1L), (k - 3L) * (k - 3L)), 3)));
  }
}
