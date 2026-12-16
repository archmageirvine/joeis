package irvine.oeis.a308;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A308035 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 2/(1 - x + sqrt(1 - 2*x + (1+4*k)*x^2)).
 * @author Gregory Morse
 */
public class A308035 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A308035() {
    super(0, k -> motzkin(-1, 1 + 4L * k));
  }
}
