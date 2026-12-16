package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307968 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 2/(1 + k*x + sqrt(1 + 2*k*x + k*(k+4)*x^2)).
 * @author Gregory Morse
 */
public class A307968 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307968() {
    super(0, k -> motzkin(k, k * (k + 4L)));
  }
}
