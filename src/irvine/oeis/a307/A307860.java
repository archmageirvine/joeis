package irvine.oeis.a307;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A307860 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 - 2*x + (1+4*k)*x^2).
 * @author Gregory Morse
 */
public class A307860 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A307860() {
    super(0, k -> inverseRoot(-2, 1 + 4L * k));
  }
}
