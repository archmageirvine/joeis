package irvine.oeis.a337;

import irvine.oeis.triangle.ColumnSeriesArray;

/**
 * A337369
 * @author Gregory Morse
 */
public class A337369 extends ColumnSeriesArray {

  /** Construct the sequence. */
  public A337369() {
    super(0, k -> nested(-2L * (k + 4L), k - 4L, true));
  }
}
