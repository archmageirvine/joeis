package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307910 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 - 2*k*x + k*(k-4)*x^2).
 * @author Gregory Morse
 */
public class A307910 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307910() {
    super(0, k -> inverseRoot(-2L * k, k * (k - 4L)));
  }
}
