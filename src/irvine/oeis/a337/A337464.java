package irvine.oeis.a337;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A337464 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of sqrt(2 / ( (1+2*(k-4)*x+((k+4)*x)^2) * (1-(k+4)*x+sqrt(1+2*(k-4)*x+((k+4)*x)^2)) )).
 * @author Gregory Morse
 */
public class A337464 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A337464() {
    super(0, k -> nested(2L * (k - 4L), -4L - k, true));
  }
}
