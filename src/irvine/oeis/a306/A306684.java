package irvine.oeis.a306;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A306684 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 2/(1 - x + sqrt(1 - 2*x + (1-4*k)*x^2)).
 * @author Gregory Morse
 */
public class A306684 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A306684() {
    super(0, k -> motzkin(-1, 1 - 4L * k));
  }
}
