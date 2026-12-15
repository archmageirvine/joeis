package irvine.oeis.a333;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A333989
 * @author Gregory Morse
 */
public class A333989 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A333989() {
    super(0, k -> RING.divide(quadratic(k - 1L, 0), quadratic(2L * (k - 1L), (k + 1L) * (k + 1L))));
  }
}
