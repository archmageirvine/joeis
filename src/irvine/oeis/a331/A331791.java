package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331791 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 2/(1 - 2*k*x + ((k-2)*x)^2 + (1 - k*x) * sqrt(1 - 2*k*x + ((k-2)*x)^2)).
 * @author Gregory Morse
 */
public class A331791 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331791() {
    super(0, k -> RING.multiply(inverseRoot(-2L * k, (k - 2L) * (k - 2L)), motzkin(-k, (k - 2L) * (k - 2L))));
  }
}
