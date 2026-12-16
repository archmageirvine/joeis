package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307847 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 - 2*x + (1-4*k^2)*x^2).
 * @author Gregory Morse
 */
public class A307847 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307847() {
    super(0, k -> inverseRoot(-2, 1 - 4L * k * k));
  }
}
