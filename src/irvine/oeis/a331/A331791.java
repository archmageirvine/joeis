package irvine.oeis.a331;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A331791
 * @author Gregory Morse
 */
public class A331791 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A331791() {
    super(0, k -> RING.multiply(inverseRoot(-2L * k, (k - 2L) * (k - 2L)), motzkin(-k, (k - 2L) * (k - 2L))));
  }
}
