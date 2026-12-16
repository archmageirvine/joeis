package irvine.oeis.a333;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A333988 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of (1-(k+1)*x) / (1-2*(k+1)*x+((k-1)*x)^2).
 * @author Gregory Morse
 */
public class A333988 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A333988() {
    super(0, k -> RING.divide(quadratic(-1L - k, 0), quadratic(-2L * (k + 1L), (k - 1L) * (k - 1L))));
  }
}
