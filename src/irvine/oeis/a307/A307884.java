package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307884 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 + 2*(k-1)*x + ((k+1)*x)^2).
 * @author Gregory Morse
 */
public class A307884 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307884() {
    super(0, k -> inverseRoot(2L * (k - 1L), (k + 1L) * (k + 1L)));
  }
}
