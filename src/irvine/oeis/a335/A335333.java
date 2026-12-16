package irvine.oeis.a335;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A335333 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of 1/sqrt(1 - 2*(2*k+1)*x + x^2).
 * @author Gregory Morse
 */
public class A335333 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A335333() {
    super(0, k -> inverseRoot(-4L * k - 2, 1));
  }
}
