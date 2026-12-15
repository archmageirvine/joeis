package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331511
 * @author Gregory Morse
 */
public class A331511 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331511() {
    super(0, k -> RING.multiply(quadratic(3L - k, 0), RING.pow(inverseRoot(-2L * (k - 1L), (k - 3L) * (k - 3L)), 3)));
  }
}
