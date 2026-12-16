package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331514 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/(1 - 2*k*x + ((k-2)*x)^2)^(3/2).
 * @author Gregory Morse
 */
public class A331514 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331514() {
    super(0, k -> RING.pow(inverseRoot(-2L * k, (k - 2L) * (k - 2L)), 3));
  }
}
