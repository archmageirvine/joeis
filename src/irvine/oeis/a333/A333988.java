package irvine.oeis.a333;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A333988
 * @author Gregory Morse
 */
public class A333988 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A333988() {
    super(0, k -> RING.divide(quadratic(-1L - k, 0), quadratic(-2L * (k + 1L), (k - 1L) * (k - 1L))));
  }
}
