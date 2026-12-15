package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331514
 * @author Gregory Morse
 */
public class A331514 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331514() {
    super(0, k -> RING.pow(inverseRoot(-2L * k, (k - 2L) * (k - 2L)), 3));
  }
}
